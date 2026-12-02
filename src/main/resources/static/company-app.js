
const $ = id => document.getElementById(id);

let currentPage = "dashboard";

let cache = {
    companies: [],
    internships: [],
    applications: [],
    interviews: []
};

const endpoints = {
    companies: "/api/company/companies",
    internships: "/api/company/internships",
    applicants: "/api/company/applications",
    interviews: "/api/company/interviews"
};

const esc = value =>
    String(value ?? "").replace(/[&<>"']/g, c => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    }[c]));

async function api(url, options = {}) {
    const response = await fetch(url, {
        headers: { "Content-Type": "application/json" },
        ...options
    });

    if (!response.ok) {
        const msg = await response.text();
        throw new Error(msg || `Request failed (${response.status})`);
    }

    return response.status === 204 ? null : response.json();
}

function notify(message, error = false) {
    $("notice").textContent = message;
    $("notice").className = "notice" + (error ? " error" : "");

    setTimeout(
        () => $("notice").classList.add("hidden"),
        3500
    );
}

async function loadAll() {
    try {
        const keys = Object.keys(endpoints);

        const values = await Promise.all(
            keys.map(k => api(endpoints[k]))
        );

        keys.forEach((k, i) => cache[k] = values[i]);

        render();

    } catch (e) {
        notify("Could not load data: " + e.message, true);
    }
}

function go(page) {
    currentPage = page;

    document.querySelectorAll(".nav-link").forEach(b =>
        b.classList.toggle("active", b.dataset.page === page)
    );

    $("pageTitle").textContent =
        page === "applicants"
            ? "Applicants"
            : page[0].toUpperCase() + page.slice(1);

    render();
}

document.querySelectorAll(".nav-link").forEach(b =>
    b.addEventListener("click", () => go(b.dataset.page))
);

function statCard(label, value, icon, sub) {
    return `
        <div class="stat">
            <div class="stat-top">
                ${label}
                <span class="stat-icon">${icon}</span>
            </div>
            <strong>${value}</strong>
            <small>${sub}</small>
        </div>
    `;
}

function dashboard() {
    return `
        <div class="welcome">
            <div>
                <h2>Welcome back, Deekshitha 👋</h2>
                <p>Here’s what’s happening with your placement activities today.</p>
            </div>

            <button class="primary" onclick="go('companies')">
                ＋ Add company
            </button>
        </div>

        <div class="stats">
            ${statCard("Registered companies", cache.companies.length, "▣", "Company partners")}
            ${statCard("Active internships", cache.internships.length, "▤", "Opportunities listed")}
            ${statCard("Total applicants", cache.applicants.length, "♙", "Student applications")}
            ${statCard("Scheduled interviews", cache.interviews.length, "◷", "Interview rounds")}
        </div>

        <div class="panel">
            <div class="panel-head">
                <div>
                    <h3>Recent internship opportunities</h3>
                    <p>Latest opportunities added to the portal</p>
                </div>

                <button class="secondary" onclick="go('internships')">
                    View all →
                </button>
            </div>

            ${internshipTable(cache.internships.slice(-5).reverse())}
        </div>
    `;
}

function internshipTable(items) {
    return items.length
        ? `
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr>
                            <th>Role</th>
                            <th>Company</th>
                            <th>Location</th>
                            <th>Stipend</th>
                            <th>Deadline</th>
                        </tr>
                    </thead>

                    <tbody>
                        ${items.map(i => `
                            <tr>
                                <td>
                                    <strong>${esc(i.title)}</strong><br>
                                    <span class="pill">${esc(i.department)}</span>
                                </td>
                                <td>${esc(i.company?.name)}</td>
                                <td>${esc(i.location)}</td>
                                <td>${esc(i.stipend)}</td>
                                <td>${esc(i.deadline)}</td>
                            </tr>
                        `).join("")}
                    </tbody>
                </table>
            </div>
        `
        : `
            <div class="empty">
                No internships added yet. Create your first opportunity.
            </div>
        `;
}

function table(headers, rows, empty = "No records found yet.") {
    return rows.length
        ? `
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr>
                            ${headers.map(h => `<th>${h}</th>`).join("")}
                        </tr>
                    </thead>

                    <tbody>
                        ${rows.join("")}
                    </tbody>
                </table>
            </div>
        `
        : `<div class="empty">${empty}</div>`;
}

function companiesPage() {
    return `
        <div class="toolbar">
            <p>Build and maintain your organisation partner directory.</p>

            <button class="primary" onclick="companyForm()">
                ＋ Add company
            </button>
        </div>

        <div id="formArea"></div>

        <div class="panel">
            <div class="panel-head">
                <div>
                    <h3>Company directory</h3>
                    <p>${cache.companies.length} registered partners</p>
                </div>

                <input
                    class="search"
                    placeholder="Search companies..."
                    oninput="filterRows(this.value,'companyTable')"
                >
            </div>

            <div id="companyTable">
                ${table(
                    ["Company", "Industry", "Location", "Email", "Actions"],
                    cache.companies.map(c => `
                        <tr>
                            <td><strong>${esc(c.name)}</strong></td>
                            <td>${esc(c.industry)}</td>
                            <td>${esc(c.location)}</td>
                            <td>${esc(c.email)}</td>
                            <td>
                                <div class="row-actions">
                                    <button class="small-btn" onclick="companyForm(${c.id})">
                                        Edit
                                    </button>

                                    <button class="small-btn" onclick="removeRecord('companies',${c.id})">
                                        Delete
                                    </button>
                                </div>
                            </td>
                        </tr>
                    `)
                )}
            </div>
        </div>
    `;
}

function companyForm(id) {
    const c = cache.companies.find(x => x.id === id) || {};

    $("formArea").innerHTML = `
        <div class="formbox">
            <h3>${id ? "Edit company" : "Add a company"}</h3>

            <form onsubmit="saveCompany(event,${id || "null"})">
                <div class="formgrid">
                    <input
                        name="name"
                        placeholder="Company name *"
                        value="${esc(c.name)}"
                        required
                    >

                    <input
                        name="industry"
                        placeholder="Industry"
                        value="${esc(c.industry)}"
                    >

                    <input
                        name="location"
                        placeholder="Location"
                        value="${esc(c.location)}"
                    >

                    <input
                        name="email"
                        type="email"
                        placeholder="Contact email"
                        value="${esc(c.email)}"
                    >

                    <input
                        name="website"
                        placeholder="Website"
                        value="${esc(c.website)}"
                    >
                </div>

                <div class="formactions">
                    <button class="primary">Save company</button>

                    <button
                        type="button"
                        class="secondary"
                        onclick="$('formArea').innerHTML=''"
                    >
                        Cancel
                    </button>
                </div>
            </form>
        </div>
    `;
}

async function saveCompany(e, id) {
    e.preventDefault();

    const data = Object.fromEntries(new FormData(e.target));

    try {
        await api(
            id ? `/api/company/companies/${id}` : "/api/company/companies",
            {
                method: id ? "PUT" : "POST",
                body: JSON.stringify(data)
            }
        );

        await loadAll();
        notify("Company saved successfully.");

    } catch (x) {
        notify(x.message, true);
    }
}

function internshipsPage() {
    return `
        <div class="toolbar">
            <p>Create and manage internship opportunities from partner companies.</p>

            <button class="primary" onclick="internshipForm()">
                ＋ Post internship
            </button>
        </div>

        <div id="formArea"></div>

        <div class="panel">
            <div class="panel-head">
                <div>
                    <h3>Internship listings</h3>
                    <p>${cache.internships.length} opportunities published</p>
                </div>
            </div>

            ${table(
                ["Position", "Company", "Department", "Location", "Stipend", "Actions"],
                cache.internships.map(i => `
                    <tr>
                        <td>
                            <strong>${esc(i.title)}</strong><br>
                            <span class="pill">${esc(i.type)}</span>
                        </td>

                        <td>${esc(i.company?.name)}</td>
                        <td>${esc(i.department)}</td>
                        <td>${esc(i.location)}</td>
                        <td>${esc(i.stipend)}</td>

                        <td>
                            <div class="row-actions">
                                <button class="small-btn" onclick="internshipForm(${i.id})">
                                    Edit
                                </button>

                                <button class="small-btn" onclick="removeRecord('internships',${i.id})">
                                    Delete
                                </button>
                            </div>
                        </td>
                    </tr>
                `)
            )}
        </div>
    `;
}

function internshipForm(id) {
    if (!cache.companies.length) {
        notify("Add a company before posting an internship.", true);
        return;
    }

    const i = cache.internships.find(x => x.id === id) || {};

    $("formArea").innerHTML = `
        <div class="formbox">
            <h3>${id ? "Edit internship" : "Post an internship"}</h3>

            <form onsubmit="saveInternship(event,${id || "null"})">
                <div class="formgrid">
                    <input
                        name="title"
                        placeholder="Job title *"
                        value="${esc(i.title)}"
                        required
                    >

                    <select name="companyId" required>
                        <option value="">Select company *</option>

                        ${cache.companies.map(c => `
                            <option
                                value="${c.id}"
                                ${i.company?.id === c.id ? "selected" : ""}
                            >
                                ${esc(c.name)}
                            </option>
                        `).join("")}
                    </select>

                    <input
                        name="department"
                        placeholder="Department"
                        value="${esc(i.department)}"
                    >

                    <input
                        name="location"
                        placeholder="Location"
                        value="${esc(i.location)}"
                    >

                    <input
                        name="stipend"
                        placeholder="Stipend (e.g. ₹15,000/month)"
                        value="${esc(i.stipend)}"
                    >

                    <input
                        name="deadline"
                        type="date"
                        value="${esc(i.deadline)}"
                    >

                    <select name="type">
                        <option>On-site</option>
                        <option>Hybrid</option>
                        <option>Remote</option>
                    </select>
                </div>

                <div class="formactions">
                    <button class="primary">Save internship</button>

                    <button
                        type="button"
                        class="secondary"
                        onclick="$('formArea').innerHTML=''"
                    >
                        Cancel
                    </button>
                </div>
            </form>
        </div>
    `;
}

async function saveInternship(e, id) {
    e.preventDefault();

    const d = Object.fromEntries(new FormData(e.target));

    try {
        await api(
            id ? `/api/company/internships/${id}` : "/api/company/internships",
            {
                method: id ? "PUT" : "POST",
                body: JSON.stringify(d)
            }
        );

        await loadAll();
        notify("Internship saved successfully.");

    } catch (x) {
        notify(x.message, true);
    }
}

function applicantsPage() {
    return `
        <div class="toolbar">
            <p>Track student applications and update their progress.</p>

            <button class="primary" onclick="applicantForm()">
                ＋ Add applicant
            </button>
        </div>

        <div id="formArea"></div>

        <div class="panel">
            <div class="panel-head">
                <div>
                    <h3>Applicant pipeline</h3>
                    <p>${cache.applicants.length} applications received</p>
                </div>
            </div>

            ${table(
                ["Student", "Email", "Internship", "CGPA", "Status", "Actions"],
                cache.applicants.map(a => `
                    <tr>
                        <td>
                            <strong>${esc(a.studentName)}</strong><br>
                            ${esc(a.department)}
                        </td>

                        <td>${esc(a.studentEmail)}</td>
                        <td>${esc(a.internship?.title)}</td>
                        <td>${esc(a.cgpa)}</td>

                        <td>
                            <select onchange="updateStatus(${a.id},this.value)">
                                <option ${a.status === "Pending" ? "selected" : ""}>Pending</option>
                                <option ${a.status === "Shortlisted" ? "selected" : ""}>Shortlisted</option>
                                <option ${a.status === "Rejected" ? "selected" : ""}>Rejected</option>
                                <option ${a.status === "Selected" ? "selected" : ""}>Selected</option>
                            </select>
                        </td>

                        <td>
                            <button class="small-btn" onclick="removeRecord('applicants',${a.id})">
                                Delete
                            </button>
                        </td>
                    </tr>
                `)
            )}
        </div>
    `;
}

function applicantForm() {
    if (!cache.internships.length) {
        notify("Post an internship before adding applicants.", true);
        return;
    }

    $("formArea").innerHTML = `
        <div class="formbox">
            <h3>Add student applicant</h3>

            <form onsubmit="saveApplicant(event)">
                <div class="formgrid">
                    <input
                        name="studentName"
                        placeholder="Student full name *"
                        required
                    >

                    <input
                        name="studentEmail"
                        type="email"
                        placeholder="Student email *"
                        required
                    >

                    <input
                        name="department"
                        placeholder="Department"
                    >

                    <input
                        name="cgpa"
                        type="number"
                        min="0"
                        max="10"
                        step=".01"
                        placeholder="CGPA"
                    >

                    <select name="internshipId" required>
                        <option value="">Select internship *</option>

                        ${cache.internships.map(i => `
                            <option value="${i.id}">
                                ${esc(i.title)} — ${esc(i.company?.name)}
                            </option>
                        `).join("")}
                    </select>
                </div>

                <div class="formactions">
                    <button class="primary">Save applicant</button>

                    <button
                        type="button"
                        class="secondary"
                        onclick="$('formArea').innerHTML=''"
                    >
                        Cancel
                    </button>
                </div>
            </form>
        </div>
    `;
}

async function saveApplicant(e) {
    e.preventDefault();

    try {
        await api("/api/company/applications", {
            method: "POST",
            body: JSON.stringify(
                Object.fromEntries(new FormData(e.target))
            )
        });

        await loadAll();
        notify("Applicant added successfully.");

    } catch (x) {
        notify(x.message, true);
    }
}

async function updateStatus(id, status) {
    try {
        await api(`/api/company/applications/${id}/status`, {
            method: "PATCH",
            body: JSON.stringify({ status })
        });

        await loadAll();
        notify("Application status updated.");

    } catch (x) {
        notify(x.message, true);
    }
}

function interviewsPage() {
    return `
        <div class="toolbar">
            <p>Schedule interviews and record recruitment outcomes.</p>

            <button class="primary" onclick="interviewForm()">
                ＋ Schedule interview
            </button>
        </div>

        <div id="formArea"></div>

        <div class="panel">
            <div class="panel-head">
                <div>
                    <h3>Interview schedule</h3>
                    <p>${cache.interviews.length} interviews scheduled</p>
                </div>
            </div>

            ${table(
                ["Candidate", "Internship", "Date", "Time", "Mode", "Result", "Actions"],
                cache.interviews.map(v => `
                    <tr>
                        <td>
                            <strong>${esc(v.application?.studentName)}</strong>
                        </td>

                        <td>${esc(v.application?.internship?.title)}</td>
                        <td>${esc(v.interviewDate)}</td>
                        <td>${esc(v.interviewTime)}</td>
                        <td>${esc(v.mode)}</td>

                        <td>
                            <select onchange="updateResult(${v.id},this.value)">
                                <option ${v.result === "Scheduled" ? "selected" : ""}>Scheduled</option>
                                <option ${v.result === "Selected" ? "selected" : ""}>Selected</option>
                                <option ${v.result === "Rejected" ? "selected" : ""}>Rejected</option>
                                <option ${v.result === "Reschedule" ? "selected" : ""}>Reschedule</option>
                            </select>
                        </td>

                        <td>
                            <button class="small-btn" onclick="removeRecord('interviews',${v.id})">
                                Delete
                            </button>
                        </td>
                    </tr>
                `)
            )}
        </div>
    `;
}

function interviewForm() {
    if (!cache.applicants.length) {
        notify("Add an applicant before scheduling an interview.", true);
        return;
    }

    $("formArea").innerHTML = `
        <div class="formbox">
            <h3>Schedule interview</h3>

            <form onsubmit="saveInterview(event)">
                <div class="formgrid">
                    <select name="applicationId" required>
                        <option value="">Select applicant *</option>

                        ${cache.applicants.map(a => `
                            <option value="${a.id}">
                                ${esc(a.studentName)} — ${esc(a.internship?.title)}
                            </option>
                        `).join("")}
                    </select>

                    <input
                        name="interviewDate"
                        type="date"
                        required
                    >

                    <input
                        name="interviewTime"
                        type="time"
                        required
                    >

                    <select name="mode">
                        <option>Online</option>
                        <option>In-person</option>
                        <option>Phone</option>
                    </select>
                </div>

                <div class="formactions">
                    <button class="primary">Schedule interview</button>

                    <button
                        type="button"
                        class="secondary"
                        onclick="$('formArea').innerHTML=''"
                    >
                        Cancel
                    </button>
                </div>
            </form>
        </div>
    `;
}

async function saveInterview(e) {
    e.preventDefault();

    try {
        await api("/api/company/interviews", {
            method: "POST",
            body: JSON.stringify(
                Object.fromEntries(new FormData(e.target))
            )
        });

        await loadAll();
        notify("Interview scheduled successfully.");

    } catch (x) {
        notify(x.message, true);
    }
}

async function updateResult(id, result) {
    try {
        await api(`/api/company/interviews/${id}/result`, {
            method: "PATCH",
            body: JSON.stringify({ result })
        });

        await loadAll();
        notify("Interview result updated.");

    } catch (x) {
        notify(x.message, true);
    }
}

async function removeRecord(type, id) {
    if (!confirm("Are you sure you want to delete this record?")) {
        return;
    }

    try {
        await api(`${endpoints[type]}/${id}`, {
            method: "DELETE"
        });

        await loadAll();
        notify("Record deleted.");

    } catch (x) {
        notify(x.message, true);
    }
}

function filterRows(value, id) {
    const q = value.toLowerCase();

    document.querySelectorAll(`#${id} tbody tr`).forEach(r =>
        r.style.display = r.innerText.toLowerCase().includes(q)
            ? ""
            : "none"
    );
}

function render() {
    const pages = {
        dashboard,
        companies: companiesPage,
        internships: internshipsPage,
        applicants: applicantsPage,
        interviews: interviewsPage
    };

    $("pageContent").innerHTML = pages[currentPage]();
}

loadAll();


// Company account context and logout control.
const companySession = JSON.parse(sessionStorage.getItem("campusCompany") || "null");
if (companySession) {
    const nameNode = document.querySelector(".profile b");
    const avatarNode = document.querySelector(".profile .avatar");
    if (nameNode) nameNode.textContent = companySession.name;
    if (avatarNode) avatarNode.textContent = (companySession.name || "C").charAt(0).toUpperCase();
}
const logoutButton = $("companyLogout");
if (logoutButton) logoutButton.addEventListener("click", () => { sessionStorage.removeItem("campusCompany"); location.href = "/company-login.html"; });
