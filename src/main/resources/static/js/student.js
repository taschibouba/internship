const token = document.querySelector('meta[name="_csrf"]').content;
const header = document.querySelector('meta[name="_csrf_header"]').content;
const base = '/api/student/internships';
let id;

async function api(url, data) {
    const options = data
        ? { method: 'POST', body: JSON.stringify(data),
            headers: { 'Content-Type': 'application/json', [header]: token } }
        : {};
    const response = await fetch(url, options);
    const json = await response.json();
    if (!response.ok) throw new Error(Object.values(json).join(', '));
    return json;
}

// textContent keeps user text from running as HTML
function show(list, items, toText) {
    const ul = document.getElementById(list);
    ul.replaceChildren(...items.map(item => {
        const li = document.createElement('li');
        li.textContent = toText(item);
        return li;
    }));
}

async function load() {
    show('steps', await api(`${base}/${id}/steps`),
        s => `${s.date} - ${s.title} (${s.validated ? 'validated' : 'waiting'})`);
    show('deliverables', await api(`${base}/${id}/deliverables`),
        d => `${d.date} - ${d.title}: ${d.url}`);
    show('observations', await api(`${base}/${id}/observations`),
        o => `${o.date} - ${o.text} ${o.recommendation || ''}`);
}

function report(e) {
    document.getElementById('error').textContent = e.message;
}

function connect(formId, path) {
    document.getElementById(formId).addEventListener('submit', async event => {
        event.preventDefault();
        const form = event.target;
        try {
            await api(`${base}/${id}/${path}`, Object.fromEntries(new FormData(form)));
            form.reset();
            document.getElementById('error').textContent = '';
            await load();
        } catch (e) {
            report(e);
        }
    });
}

async function start() {
    const mine = await api(base);
    const info = document.getElementById('info');
    if (mine.length === 0) {
        info.textContent = 'No internship assigned yet.';
        return;
    }
    // Shows the first internship
    const i = mine[0];
    id = i.id;
    info.textContent = `${i.company}, ${i.startDate} to ${i.endDate}, ${i.status}. Teacher: ${i.teacher || 'not assigned'}`;
    connect('stepForm', 'steps');
    connect('deliverableForm', 'deliverables');
    await load();
}

start().catch(report);