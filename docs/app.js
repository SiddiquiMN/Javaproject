(() => {
  const STORAGE_KEY = "mist_attendance_demo_v1";

  function loadState() {
    try {
      const saved = localStorage.getItem(STORAGE_KEY);
      if (saved) {
        return JSON.parse(saved);
      }
    } catch (_) {}
    return structuredClone(window.MIST_SEED_DATA);
  }

  function saveState() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
    } catch (_) {}
  }

  let state = loadState();
  let currentTeacher = null;
  let selectedCourse = "JAVA";
  let selectedDate = "Jan 16,2022";
  let workingMarks = {};

  function showScreen(id) {
    document.querySelectorAll(".frame").forEach((el) => el.classList.remove("active"));
    document.getElementById(id).classList.add("active");
  }

  function formatPickerDate(isoStr) {
    if (!isoStr) {
      return formatDateObj(new Date());
    }
    const [y, m, d] = isoStr.split("-").map(Number);
    return formatDateObj(new Date(y, m - 1, d));
  }

  function formatDateObj(d) {
    const months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
    const dd = String(d.getDate()).padStart(2, "0");
    return `${months[d.getMonth()]} ${dd},${d.getFullYear()}`;
  }

  function toIsoDate(d) {
    const m = String(d.getMonth() + 1).padStart(2, "0");
    const day = String(d.getDate()).padStart(2, "0");
    return `${d.getFullYear()}-${m}-${day}`;
  }

  function classify(pct) {
    if (pct > 75.0) return "Collegiate";
    if (pct >= 60.0) return "Non-Collegiate";
    return "Dis-Collegiate";
  }

  // Welcome -> Login
  document.getElementById("btnEnter").addEventListener("click", () => {
    showScreen("screen-login");
  });

  // Login
  function attemptLogin(uid, pw) {
    const errEl = document.getElementById("loginError");
    const teacher = state.teachers.find(
      (t) => t.userId === uid.trim() && t.password === pw.trim()
    );
    if (!teacher) {
      errEl.classList.remove("hidden");
      return;
    }
    errEl.classList.add("hidden");
    currentTeacher = teacher;
    openChooseScreen();
  }

  document.getElementById("loginForm").addEventListener("submit", (e) => {
    e.preventDefault();
    attemptLogin(
      document.getElementById("loginUserId").value,
      document.getElementById("loginPassword").value
    );
  });

  document.querySelectorAll(".demo-chip").forEach((chip) => {
    chip.addEventListener("click", () => {
      const uid = chip.dataset.uid;
      const pw = chip.dataset.pw;
      document.getElementById("loginUserId").value = uid;
      document.getElementById("loginPassword").value = pw;
      attemptLogin(uid, pw);
    });
  });

  // Logout
  document.querySelectorAll(".js-logout").forEach((btn) => {
    btn.addEventListener("click", () => {
      currentTeacher = null;
      document.getElementById("loginPassword").value = "";
      showScreen("screen-login");
    });
  });

  // Choose screen
  function openChooseScreen() {
    document.getElementById("teacherBanner").textContent = currentTeacher.name;
    const courseSel = document.getElementById("courseSelect");
    courseSel.innerHTML = "";
    currentTeacher.courses.forEach((c) => {
      const opt = document.createElement("option");
      opt.value = c;
      opt.textContent = c;
      courseSel.appendChild(opt);
    });
    selectedCourse = currentTeacher.courses[0] || "JAVA";
    courseSel.value = selectedCourse;
    document.getElementById("dateInput").value = toIsoDate(new Date());
    showScreen("screen-choose");
  }

  document.getElementById("courseSelect").addEventListener("change", (e) => {
    selectedCourse = e.target.value;
  });

  document.getElementById("btnGoAttendance").addEventListener("click", () => {
    selectedCourse = document.getElementById("courseSelect").value;
    selectedDate = formatPickerDate(document.getElementById("dateInput").value);
    openAttendanceScreen();
  });

  document.getElementById("btnGoStudentReport").addEventListener("click", () => {
    selectedCourse = document.getElementById("courseSelect").value;
    openStudentReportScreen();
  });

  // Attendance Sheet
  function openAttendanceScreen() {
    const code = state.courseDisplay[selectedCourse] || selectedCourse;
    document.getElementById("attCourseCode").textContent = `${code} (${selectedCourse})`;
    document.getElementById("attDateBadge").textContent = selectedDate;
    document.getElementById("chatFileName").value = "";
    document.getElementById("chatFeedback").classList.add("hidden");

    const courseDates = state.attendance[selectedCourse] || {};
    const existing = courseDates[selectedDate] || {};
    workingMarks = {};
    state.students.forEach((s) => {
      workingMarks[s.roll] = existing[s.roll] === "Pr";
    });

    renderAttendanceTable();
    showScreen("screen-attendance");
  }

  function renderAttendanceTable() {
    const tbody = document.querySelector("#attendanceTable tbody");
    tbody.innerHTML = "";
    state.students.forEach((s) => {
      const tr = document.createElement("tr");
      tr.innerHTML = `
        <td>${s.roll}</td>
        <td>${s.name}</td>
        <td class="center"><input type="checkbox" data-roll="${s.roll}" ${workingMarks[s.roll] ? "checked" : ""} /></td>
      `;
      tr.querySelector("input").addEventListener("change", (e) => {
        workingMarks[s.roll] = e.target.checked;
        updateLiveCount();
      });
      tbody.appendChild(tr);
    });
    updateLiveCount();
  }

  function updateLiveCount() {
    const total = state.students.length;
    const pr = Object.values(workingMarks).filter(Boolean).length;
    document.getElementById("attLiveCount").textContent = `${pr} Present / ${total - pr} Absent`;
  }

  document.getElementById("btnMarkAllPresent").addEventListener("click", () => {
    state.students.forEach((s) => (workingMarks[s.roll] = true));
    renderAttendanceTable();
  });

  document.getElementById("btnClearAll").addEventListener("click", () => {
    state.students.forEach((s) => (workingMarks[s.roll] = false));
    renderAttendanceTable();
  });

  function applyChatText(text, label) {
    const matches = text.match(/\b\d{6,12}\b/g) || [];
    const rollSet = new Set(matches);
    let matchedCount = 0;
    state.students.forEach((s) => {
      if (rollSet.has(s.roll)) {
        workingMarks[s.roll] = true;
        matchedCount++;
      }
    });
    renderAttendanceTable();
    document.getElementById("chatFileName").value = label;
    const toast = document.getElementById("chatFeedback");
    toast.textContent = `Extracted ${rollSet.size} roll ID(s) from ${label}; marked ${matchedCount} student(s) Present.`;
    toast.classList.remove("hidden");
  }

  document.getElementById("chatFileInput").addEventListener("change", (e) => {
    const file = e.target.files[0];
    if (!file) return;
    const reader = new FileReader();
    reader.onload = () => applyChatText(String(reader.result || ""), file.name);
    reader.readAsText(file);
  });

  document.getElementById("btnSampleChat").addEventListener("click", () => {
    const sample = [
      "10:02:11 From Abrar Ahmed(202014001) : 202014001",
      "10:02:24 From Abrar Faiyaz Khan : 202014002",
      "10:03:05 From Adib hossain : 202014003",
      "10:03:49 From M N Alam Siddiqui : 202014021",
      "10:04:12 From Sachitra Haldar : 201914060"
    ].join("\n");
    applyChatText(sample, "sample_meeting_chat.txt");
  });

  document.getElementById("btnAttBack").addEventListener("click", openChooseScreen);

  document.getElementById("btnSaveAttendance").addEventListener("click", () => {
    if (!state.attendance[selectedCourse]) {
      state.attendance[selectedCourse] = {};
    }
    const dayRecord = {};
    let pr = 0;
    let ab = 0;
    state.students.forEach((s) => {
      if (workingMarks[s.roll]) {
        dayRecord[s.roll] = "Pr";
        pr++;
      } else {
        dayRecord[s.roll] = "Ab";
        ab++;
      }
    });
    state.attendance[selectedCourse][selectedDate] = dayRecord;

    if (!state.summaries[selectedCourse]) {
      state.summaries[selectedCourse] = [];
    }
    const sumList = state.summaries[selectedCourse];
    const existingSum = sumList.find((x) => x.date === selectedDate);
    if (existingSum) {
      existingSum.present = pr;
      existingSum.absent = ab;
    } else {
      sumList.push({ date: selectedDate, present: pr, absent: ab });
    }
    saveState();
    openSummaryScreen(pr, ab);
  });

  // Summary Screen
  function openSummaryScreen(pr, ab) {
    document.getElementById("sumDateVal").textContent = selectedDate;
    document.getElementById("sumPresentVal").textContent = pr;
    document.getElementById("sumAbsentVal").textContent = ab;
    const tbody = document.querySelector("#summaryTable tbody");
    tbody.innerHTML = "";
    (state.summaries[selectedCourse] || []).forEach((row) => {
      const tr = document.createElement("tr");
      tr.innerHTML = `<td>${row.date}</td><td>${row.present}</td><td>${row.absent}</td>`;
      tbody.appendChild(tr);
    });
    showScreen("screen-summary");
  }

  document.getElementById("btnSummaryBack").addEventListener("click", openChooseScreen);

  // Student Report
  function openStudentReportScreen() {
    document.getElementById("reportError").classList.add("hidden");
    document.getElementById("studentReportCard").classList.add("hidden");
    const dl = document.getElementById("rollSuggestions");
    dl.innerHTML = "";
    state.students.forEach((s) => {
      const opt = document.createElement("option");
      opt.value = s.roll;
      opt.label = s.name;
      dl.appendChild(opt);
    });
    document.getElementById("rollSearchInput").value = "202014001";
    showScreen("screen-student-report");
    previewStudentReport();
  }

  function previewStudentReport() {
    const roll = document.getElementById("rollSearchInput").value.trim();
    const errEl = document.getElementById("reportError");
    const card = document.getElementById("studentReportCard");
    const stu = state.students.find((s) => s.roll === roll);
    if (!stu) {
      card.classList.add("hidden");
      errEl.textContent = `Student of roll "${roll}" was not found in ${selectedCourse}.`;
      errEl.classList.remove("hidden");
      return;
    }
    errEl.classList.add("hidden");

    const courseDates = state.attendance[selectedCourse] || {};
    const dateKeys = Object.keys(courseDates);
    let pr = 0;
    dateKeys.forEach((d) => {
      if (courseDates[d][roll] === "Pr") pr++;
    });
    const total = dateKeys.length;
    const ab = total - pr;
    const pct = total > 0 ? (pr * 100.0) / total : 0;
    const status = classify(pct);

    document.getElementById("srName").textContent = stu.name;
    document.getElementById("srCourse").textContent = `${state.courseDisplay[selectedCourse] || selectedCourse} (${selectedCourse})`;
    document.getElementById("srTotal").textContent = total;
    document.getElementById("srPresent").textContent = pr;
    document.getElementById("srAbsent").textContent = ab;
    document.getElementById("srStatus").textContent = `${status} (${pct.toFixed(1)}%)`;
    card.classList.remove("hidden");
  }

  document.getElementById("btnPreviewReport").addEventListener("click", previewStudentReport);
  document.getElementById("rollSearchInput").addEventListener("keydown", (e) => {
    if (e.key === "Enter") {
      e.preventDefault();
      previewStudentReport();
    }
  });
  document.getElementById("btnReportBack").addEventListener("click", openChooseScreen);
  document.getElementById("btnGoOverall").addEventListener("click", openOverallScreen);

  // Overall Report
  function openOverallScreen() {
    renderOverallTable();
    showScreen("screen-overall");
  }

  function renderOverallTable() {
    const criteria = document.getElementById("criteriaSelect").value;
    const courseDates = state.attendance[selectedCourse] || {};
    const dateKeys = Object.keys(courseDates);
    const total = dateKeys.length;
    const tbody = document.querySelector("#overallTable tbody");
    tbody.innerHTML = "";

    let count = 0;
    state.students.forEach((stu) => {
      let pr = 0;
      dateKeys.forEach((d) => {
        if (courseDates[d][stu.roll] === "Pr") pr++;
      });
      const pct = total > 0 ? (pr * 100.0) / total : 0;
      const status = classify(pct);
      let matches = true;
      if (criteria === "Collegiate") matches = pct > 75.0;
      else if (criteria === "Non Collegiate") matches = pct >= 60.0 && pct <= 75.0;
      else if (criteria === "Dis Collegiate") matches = pct < 60.0;

      if (matches) {
        count++;
        const tr = document.createElement("tr");
        tr.innerHTML = `<td>${stu.name}</td><td>${stu.roll}</td><td>${pct.toFixed(1)}% (${status})</td>`;
        tbody.appendChild(tr);
      }
    });
    document.getElementById("overallCountPill").textContent = `${count} student(s)`;
  }

  document.getElementById("criteriaSelect").addEventListener("change", renderOverallTable);
  document.getElementById("btnOverallBack").addEventListener("click", openChooseScreen);
  document.getElementById("btnDownloadPdf").addEventListener("click", () => window.print());

  document.getElementById("resetDemoBtn").addEventListener("click", () => {
    localStorage.removeItem(STORAGE_KEY);
    state = loadState();
    currentTeacher = null;
    showScreen("screen-welcome");
  });
})();
