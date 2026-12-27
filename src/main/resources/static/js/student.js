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
function el(tag, text, className) {
    const node = document.createElement(tag);
    node.textContent = text;
    if (className) node.className = className;
    return node;
}

function show(list, items, fill, emptyText) {
    const rows = items.map(item => {
        const li = document.createElement('li');
        fill(li, item);
        return li;
    });
    if (rows.length === 0) rows.push(el('li', emptyText, 'empty'));
    document.getElementById(list).replaceChildren(...rows);
}

function fillStep(li, s) {
    li.append(el('strong', s.title),
        el('span', s.validated ? 'Validated' : 'Waiting', s.validated ? 'badge ok' : 'badge wait'),
        el('p', s.description || ''),
        el('p', s.date, 'meta'));
}

function fillDeliverable(li, d) {
    const link = el('a', d.url);
    // Only web addresses become clickable
    if (/^https?:\/\//i.test(d.url)) {
        link.href = d.url;
        link.target = '_blank';
        link.rel = 'noopener';
    }
    const line = el('p', '');
    line.append(link);
    li.append(el('strong', d.title), line, el('p', d.date, 'meta'));
}

function fillObservation(li, o) {
    li.append(el('p', o.text));
    if (o.recommendation) li.append(el('p', `Recommendation: ${o.recommendation}`));
    li.append(el('p', o.date, 'meta'));
}

async function load() {
    show('steps', await api(`${base}/${id}/steps`), fillStep, 'No progress declared yet.');
    show('deliverables', await api(`${base}/${id}/deliverables`), fillDeliverable, 'No deliverable submitted yet.');
    show('observations', await api(`${base}/${id}/observations`), fillObservation, 'No observation from your supervisor yet.');
}

// Share of the internship period that has already passed
function showPeriod(start, end) {
    const percent = Math.round((Date.now() - new Date(start)) / (new Date(end) - new Date(start)) * 100);
    const value = Math.min(100, Math.max(0, percent));
    document.getElementById('periodBar').value = value;
    document.getElementById('periodText').textContent = `${value}% of the internship period has passed`;
    document.getElementById('period').hidden = false;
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
        document.querySelector('main').hidden = true;
        return;
    }
    // Shows the first internship
    const i = mine[0];
    id = i.id;
    info.textContent = `${i.company}, ${i.startDate} to ${i.endDate}, ${i.status}. Teacher: ${i.teacher || 'not assigned'}`;
    showPeriod(i.startDate, i.endDate);
    connect('stepForm', 'steps');
    connect('deliverableForm', 'deliverables');
    await load();
}

start().catch(report);