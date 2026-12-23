const API = "http://localhost:8080/api";
let selectedJobId = null;
const jobList = document.getElementById("jobList");
const message = document.getElementById("message");
const dialog = document.getElementById("applyDialog");

async function loadJobs(keyword = "", location = "") {
  message.textContent = "Loading jobs…";
  jobList.innerHTML = "";
  try {
    const params = new URLSearchParams();
    if (keyword) params.set("keyword", keyword);
    if (location) params.set("location", location);
    const response = await fetch(`${API}/jobs?${params}`);
    if (!response.ok) throw new Error("Could not load jobs");
    const jobs = await response.json();
    message.textContent = jobs.length ? `${jobs.length} opportunity/opportunities found` : "No jobs found. Try another search.";
    jobs.forEach(job => {
      const card = document.createElement("article");
      card.className = "job-card";
      const title = document.createElement("h3"); title.textContent = job.title;
      const company = document.createElement("div"); company.className = "company"; company.textContent = job.company;
      const meta = document.createElement("div"); meta.className = "meta";
      [job.location, job.type, job.salary || "Salary not specified"].forEach(value => {
        const tag = document.createElement("span"); tag.className = "tag"; tag.textContent = value; meta.append(tag);
      });
      const desc = document.createElement("p"); desc.className = "description"; desc.textContent = job.description;
      const button = document.createElement("button"); button.className = "apply"; button.textContent = "Apply now";
      button.addEventListener("click", () => { selectedJobId = job.id; dialog.showModal(); });
      card.append(title, company, meta, desc, button); jobList.append(card);
    });
  } catch (error) {
    message.textContent = "Unable to connect to the backend. Start the Java server and check MySQL setup.";
  }
}

document.getElementById("searchForm").addEventListener("submit", event => {
  event.preventDefault();
  loadJobs(document.getElementById("keyword").value.trim(), document.getElementById("location").value.trim());
});
document.getElementById("showAll").addEventListener("click", () => loadJobs());
document.getElementById("loginBtn").addEventListener("click", () => alert("Candidate login can be added as the next feature."));

document.getElementById("jobForm").addEventListener("submit", async event => {
  event.preventDefault();
  const form = new FormData(event.target);
  const job = Object.fromEntries(form.entries());
  try {
    const response = await fetch(`${API}/jobs`, {method:"POST", headers:{"Content-Type":"application/json"}, body:JSON.stringify(job)});
    if (!response.ok) throw new Error();
    alert("Job posted successfully!");
    event.target.reset(); loadJobs();
  } catch { alert("Could not post job. Make sure the Java backend is running."); }
});

document.getElementById("applyForm").addEventListener("submit", async event => {
  event.preventDefault();
  const application = Object.fromEntries(new FormData(event.target).entries());
  application.jobId = selectedJobId;
  try {
    const response = await fetch(`${API}/applications`, {method:"POST", headers:{"Content-Type":"application/json"}, body:JSON.stringify(application)});
    if (!response.ok) throw new Error();
    alert("Application submitted successfully!");
    event.target.reset(); dialog.close();
  } catch { alert("Application failed. Please check the backend and try again."); }
});
loadJobs();
