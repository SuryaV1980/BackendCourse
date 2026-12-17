/**
 * Surya Portfolio — Interactive JS Controller
 * Powers: theme persistence, dynamic works/journey rendering, search & filters,
 * interactive ingredients pot with live stack matching, contact links, and back-to-top.
 */

const LINKS = {
  email: "",
  github: "https://github.com/SuryaV1980",
  linkedin: "https://www.linkedin.com/in/surya-v-a25659219/"
};

const ING = [
  { n: "Core Java", s: "be", match: { label: "Java OOPs", type: "java", path: "OOPs/index.html" } },
  { n: "OOP", s: "be", match: { label: "OOP Tasks", type: "java", path: "OOPs_Assignment/index.html" } },
  { n: "Collections", s: "be", match: { label: "Collections", type: "java", path: "Collection_Framework/index.html" } },
  { n: "JDBC", s: "be", match: { label: "JDBC & SQL", type: "java", path: "jdbc/index.html" } },
  { n: "MySQL", s: "be", match: { label: "school_db JDBC", type: "java", path: "JDBC_Assignment/index.html" } },
  { n: "Servlets", s: "be", match: { label: "Student Portal", type: "java", path: "Servlet_Assignment/index.html" } },
  { n: "HTML", s: "fe", match: { label: "HTML5 Tasks", type: "fe", path: "1_HTML/Day-9/index.html" } },
  { n: "CSS", s: "fe", match: { label: "CSS3 Tasks", type: "fe", path: "2_CSS/CSS-Day-10/index.html" } },
  { n: "JavaScript", s: "fe", match: { label: "JS Exercises", type: "fe", path: "5_JS/Day-19/index.html" } },
  { n: "Bootstrap", s: "fe", match: { label: "Bootstrap UI", type: "fe", path: "3_Boot_Strap/bootstrapclass/index.html" } },
  { n: "Tailwind CSS", s: "fe", match: { label: "Tailwind Project", type: "fe", path: "4_TailWind/project/webpage.html" } },
  { n: "React", s: "fe", match: { label: "React Day 6", type: "fe", path: "6_React/Day-6/index.html" } },
  { n: "JPA (Beginner)", s: "be" },
  { n: "Spring Boot (Beginner)", s: "be" },
  { n: "Git", s: "both" }
];

const LEARNING_JOURNEY = [
  {
    number: "01",
    title: "Java – Variable Types",
    track: "java",
    group: "java-core",
    viewerPath: "Variable_Types/index.html",
    items: [
      { title: "Student Registration", topic: "Instance variables", hash: "#studentregistration" },
      { title: "Employee Counter", topic: "Static counter", hash: "#employeecounter" },
      { title: "Electricity Bill", topic: "Local slab variables", hash: "#electricitybillcalculator" }
    ]
  },
  {
    number: "02",
    title: "Java – Methods Assignment",
    track: "java",
    group: "java-core",
    viewerPath: "Method/index.html",
    items: [
      { title: "Employee Salary", topic: "Gross & net pay methods", hash: "#employeesalary" },
      { title: "Student Result", topic: "5-subject grading", hash: "#studentresult" },
      { title: "Shopping Cart", topic: "Membership discounts", hash: "#shoppingcart" },
      { title: "Electricity Bill", topic: "Progressive slab billing", hash: "#electricitybill" },
      { title: "Banking Operations", topic: "Deposit & withdrawal", hash: "#bankoperations" }
    ]
  },
  {
    number: "03",
    title: "Java – Constructors",
    track: "java",
    group: "java-core",
    viewerPath: "Constructor/index.html",
    items: [
      { title: "Student (Default)", topic: "Default constructor", hash: "#student" },
      { title: "Bank Account", topic: "No-arg constructor", hash: "#bankaccount" },
      { title: "Employee (Parameterized)", topic: "this keyword", hash: "#employee" },
      { title: "Product (Overloading)", topic: "Constructor overloading", hash: "#product" },
      { title: "Student Records (Copy)", topic: "Copy constructor", hash: "#studentrecords" }
    ]
  },
  {
    number: "04",
    title: "Java – OOP Concepts",
    track: "java",
    group: "java-core",
    viewerPath: "OOPs/index.html",
    items: [
      { title: "Constructor Overloading", topic: "Student overloads", hash: "#studentoverloading" },
      { title: "Overloading & Overriding", topic: "Polymorphism demo", hash: "#polymorphismdemo" },
      { title: "Bank Encapsulation", topic: "Getters, setters & guards", hash: "#bankaccountencapsulation" },
      { title: "Inheritance & Responsibility", topic: "Developer & Manager", hash: "#employeeresponsibility" },
      { title: "Abstract Payment", topic: "UPI & Card polymorphism", hash: "#paymentpolymorphism" }
    ]
  },
  {
    number: "04b",
    title: "Java – OOPs Tasks",
    track: "java",
    group: "java-more",
    viewerPath: "OOPs_Assignment/index.html",
    items: [
      { title: "Constructor Overloading", topic: "StudentRecord", hash: "#constructoroverloading" },
      { title: "Method Overloading", topic: "Calculator", hash: "#methodoverloading" },
      { title: "Method Overriding", topic: "Employee bonuses", hash: "#methodoverriding" },
      { title: "Encapsulation", topic: "BankAccount", hash: "#encapsulation" },
      { title: "Inheritance", topic: "StaffMember", hash: "#inheritance" },
      { title: "Abstraction", topic: "Payment abstraction", hash: "#abstraction" }
    ]
  },
  {
    number: "05",
    title: "Java – Inheritance",
    track: "java",
    group: "java-more",
    viewerPath: "Inheritance/index.html",
    items: [
      { title: "Employee Hierarchy", topic: "Developer & Tester", hash: "#employee" },
      { title: "Vehicle Hierarchy", topic: "Car & Bike", hash: "#vehicle" }
    ]
  },
  {
    number: "06",
    title: "Java – Control Statements",
    track: "java",
    group: "java-more",
    viewerPath: "Control%20Statement/index.html",
    items: [
      { title: "ATM Simulation", topic: "Nested if-else", hash: "#atm" },
      { title: "Electricity Bill", topic: "if-else-if ladder", hash: "#electricity" },
      { title: "Login Attempt", topic: "while loop & break", hash: "#login" },
      { title: "Skip Multiples of 3", topic: "for loop & continue", hash: "#skipmultiples" },
      { title: "Student Grade", topic: "Grade validation", hash: "#studentgrade" }
    ]
  },
  {
    number: "07",
    title: "Java – Array Assignment",
    track: "java",
    group: "java-more",
    viewerPath: "assignment/index.html",
    items: [
      { title: "Array Average", topic: "Sum & average", hash: "#average" },
      { title: "Even & Odd Count", topic: "Parity count", hash: "#evenodd" },
      { title: "Largest Number", topic: "Max element", hash: "#largest" },
      { title: "Positive/Negative/Zero", topic: "Sign tally", hash: "#numbercount" },
      { title: "Smallest Number", topic: "Min element", hash: "#smallest" }
    ]
  },
  {
    number: "08",
    title: "Java – Patterns (20 Tasks)",
    track: "java",
    group: "java-more",
    viewerPath: "Patterns/index.html",
    items: [
      { title: "Square Hollow", topic: "Border matrix", hash: "#squarehollow" },
      { title: "Number Triangular", topic: "Number triangle", hash: "#numbertriangular" },
      { title: "Num Increasing Pyramid", topic: "Ascending pyramid", hash: "#numberincpyramid" },
      { title: "Num Reverse Pyramid", topic: "Descending pyramid", hash: "#numberincrevpyramid" },
      { title: "Num Changing Pyramid", topic: "Running counter", hash: "#numberchangingpyramid" },
      { title: "Zero-One Triangle", topic: "Binary parity", hash: "#zeroonetriangle" },
      { title: "Palindrome Triangular", topic: "Mirrored numbers", hash: "#palindrometriangular" },
      { title: "Rhombus Pattern", topic: "Offset stars", hash: "#rhombus" },
      { title: "Diamond Pattern", topic: "Dual pyramid", hash: "#diamond" },
      { title: "Butterfly Star", topic: "Wing pattern", hash: "#butterfly" },
      { title: "Square Fill", topic: "Solid grid", hash: "#squarefill" },
      { title: "Right Half Pyramid", topic: "Left-aligned stars", hash: "#righthalf" },
      { title: "Rev Right Half Pyramid", topic: "Inverted left stars", hash: "#revrighthalf" },
      { title: "Left Half Pyramid", topic: "Right-aligned stars", hash: "#lefthalf" },
      { title: "Rev Left Half Pyramid", topic: "Inverted right stars", hash: "#revlefthalf" },
      { title: "K Pattern", topic: "Hourglass half", hash: "#kpattern" },
      { title: "Triangle Star", topic: "Equilateral stars", hash: "#trianglestar" },
      { title: "Rev Number Triangle", topic: "Inverted numbers", hash: "#revnumbertriangle" },
      { title: "Mirror Image Triangle", topic: "Symmetric numbers", hash: "#mirrorimagetriangle" },
      { title: "Hollow Triangle", topic: "Outline triangle", hash: "#hollowtriangle" }
    ]
  },
  {
    number: "09",
    title: "Java – String Assignment",
    track: "java",
    group: "java-more",
    viewerPath: "String_Assignment/index.html",
    items: [
      { title: "First Non-Repeated Char", topic: "Frequency scan", hash: "#findstring" },
      { title: "Remove Duplicates", topic: "Ordered dedup", hash: "#duplicate" },
      { title: "Reverse Words", topic: "Sentence words", hash: "#reverse" }
    ]
  },
  {
    number: "10a",
    title: "Java – JDBC Assignment",
    track: "java",
    group: "java-more",
    viewerPath: "jdbc/index.html",
    items: [
      { title: "Statement Operations", topic: "Direct SQL CRUD", hash: "#statement" },
      { title: "PreparedStatement", topic: "Parameterized Scanner", hash: "#preparedstatement" },
      { title: "CallableStatement", topic: "IN/OUT procedures", hash: "#callablestatement" },
      { title: "Transactions & Batch", topic: "Commit & Savepoint", hash: "#transaction" },
      { title: "SQL Schema & Procedures", topic: "student.sql", hash: "#sql" }
    ]
  },
  {
    number: "10b",
    title: "Java – JDBC (school_db)",
    track: "java",
    group: "java-more",
    viewerPath: "JDBC_Assignment/index.html",
    items: [
      { title: "Statement", topic: "CRUD queries", hash: "#statement" },
      { title: "PreparedStatement", topic: "Parameterized SQL", hash: "#preparedstatement" },
      { title: "CallableStatement", topic: "Stored procedures", hash: "#callablestatement" },
      { title: "Transactions & Batch", topic: "Batch & rollback", hash: "#transaction" }
    ]
  },
  {
    number: "11",
    title: "Java – Collection Framework",
    track: "java",
    group: "java-more",
    viewerPath: "Collection_Framework/index.html",
    items: [
      { title: "Student Marks (ArrayList)", topic: "Indexed list", hash: "#studentmarks" },
      { title: "Music Player (LinkedList)", topic: "Deque playlist", hash: "#musicplayer" },
      { title: "Unique Emails (HashSet)", topic: "Unique set", hash: "#emailregistration" }
    ]
  },
  {
    number: "12",
    title: "Java – Map Assignment",
    track: "java",
    group: "java-more",
    viewerPath: "map%20assignement/index.html",
    items: [
      { title: "Employee Records (HashMap)", topic: "Key-value map", hash: "#employeerecords" },
      { title: "Customer Orders (LinkedHashMap)", topic: "Insertion order", hash: "#customerorders" },
      { title: "Student Roll Numbers (TreeMap)", topic: "Sorted keys", hash: "#studentrollnumbers" }
    ]
  },
  {
    number: "13",
    title: "Java – Servlets (Tomcat 11)",
    track: "java",
    group: "java-more",
    viewerPath: "Servlet_Assignment/index.html",
    items: [
      { title: "Student Registration", topic: "@WebServlet POST", hash: "#register" },
      { title: "Student Login", topic: "doPost & redirect", hash: "#login" }
    ]
  },
  {
    number: "14",
    title: "Frontend – HTML5",
    track: "frontend",
    group: "frontend",
    items: [
      { title: "Day 1 (Task)", topic: "Semantic markup", path: "1_HTML/DAY-1/TASK/index.html" },
      { title: "Day 1 (Example)", topic: "Document basics", path: "1_HTML/DAY-1/EXAMPLE/index.html", wrapInViewer: true },
      { title: "Day 2", topic: "Links & lists", path: "1_HTML/Day-2/Task/index.html" },
      { title: "Day 3", topic: "Tables & media", path: "1_HTML/Day-3/Task/index.html" },
      { title: "Day 4", topic: "Page sections", path: "1_HTML/Day-4/index.html" },
      { title: "Day 5", topic: "HTML5 forms", path: "1_HTML/Day-5/index.html" },
      { title: "Day 5 (Task 1)", topic: "Form layout", path: "1_HTML/Day-5/Assignment/Task-1/index.html", wrapInViewer: true },
      { title: "Day 5 (Task 2)", topic: "Input attributes", path: "1_HTML/Day-5/Assignment/Task-2/index.html", wrapInViewer: true },
      { title: "Day 6", topic: "Interactive elements", path: "1_HTML/Day-6/index.html" },
      { title: "Day 7", topic: "Content grouping", path: "1_HTML/Day-7/index.html" },
      { title: "Day 8", topic: "Tables & forms", path: "1_HTML/Day-8/index.html" },
      { title: "Day 9", topic: "HTML5 capstone", path: "1_HTML/Day-9/index.html" }
    ]
  },
  {
    number: "15",
    title: "Frontend – CSS3",
    track: "frontend",
    group: "frontend",
    items: [
      { title: "Day 1", topic: "Selectors & type", path: "2_CSS/CSS_Day-1/Assignment/index.html" },
      { title: "Day 2 (Assignment)", topic: "Box model", path: "2_CSS/CSS_Day-2/Assignment/index.html" },
      { title: "Day 2 (Task)", topic: "Card layout", path: "2_CSS/CSS_Day-2/Task/index.html", wrapInViewer: true },
      { title: "Day 3", topic: "Positioning", path: "2_CSS/CSS_Day-3/Assignment/index.html" },
      { title: "Day 4", topic: "Flexbox", path: "2_CSS/CSS_Day-4/Assignment/index.html" },
      { title: "Day 5", topic: "CSS Grid", path: "2_CSS/CSS_Day-5/index.html" },
      { title: "Day 6", topic: "Hover transitions", path: "2_CSS/CSS_Day-6/index.html" },
      { title: "Day 7", topic: "Landing page", path: "2_CSS/CSS_Day-7/index.html" },
      { title: "Day 8", topic: "Animations", path: "2_CSS/CSS-Day-8/index.html" },
      { title: "Day 9", topic: "Responsive rules", path: "2_CSS/CSS-Day-9/index.html" },
      { title: "Day 10", topic: "CSS3 challenge", path: "2_CSS/CSS-Day-10/index.html" }
    ]
  },
  {
    number: "16",
    title: "Frontend – Bootstrap 5 & Tailwind",
    track: "frontend",
    group: "frontend",
    items: [
      { title: "Bootstrap Day 1", topic: "Grid & utilities", path: "3_Boot_Strap/Day-1/index.html" },
      { title: "Bootstrap Day 2", topic: "Components", path: "3_Boot_Strap/Day-2/index.html" },
      { title: "Bootstrap Class", topic: "Showcase", path: "3_Boot_Strap/bootstrapclass/index.html", wrapInViewer: true },
      { title: "Bootstrap Day 5", topic: "Article layout", path: "3_Boot_Strap/Day-5/article.html", wrapInViewer: true },
      { title: "Tailwind Day 1", topic: "Utility classes", path: "4_TailWind/Day-1/index.html" },
      { title: "Tailwind Day 2", topic: "Webpage project", path: "4_TailWind/project/index.html" }
    ]
  },
  {
    number: "17",
    title: "Frontend – JavaScript",
    track: "frontend",
    group: "frontend",
    items: [
      { title: "Day-1", topic: "Variables & types", path: "5_JS/Day-2/index.html" },
      { title: "Day-2", topic: "Operators", path: "5_JS/Day-3/index.html" },
      { title: "Day-3", topic: "Conditionals", path: "5_JS/Day-4/index.html" },
      { title: "Day-4", topic: "Loops", path: "5_JS/Day-5/index.html" },
      { title: "Day-5", topic: "Functions", path: "5_JS/Day-6/index.html" },
      { title: "Day-6", topic: "Arrays", path: "5_JS/Day-7/index.html" },
      { title: "Day-7", topic: "Objects", path: "5_JS/Day-8/index.html" },
      { title: "Day-8", topic: "Strings & Math", path: "5_JS/Day-9/index.html" },
      { title: "Day-9", topic: "DOM querying", path: "5_JS/Day-10/index.html" },
      { title: "Day-10", topic: "Events", path: "5_JS/Day-11/index.html" },
      { title: "Day-11", topic: "Dynamic UI", path: "5_JS/Day-12/index.html" },
      { title: "Day-12", topic: "Form validation", path: "5_JS/Day-13/index.html" },
      { title: "Day-13", topic: "Timers", path: "5_JS/Day-14/index.html" },
      { title: "Day-14", topic: "ES6+ syntax", path: "5_JS/Day-15/index.html" },
      { title: "Day-15 (Assignment)", topic: "Assignment set", path: "5_JS/Day-16/assignment/index.html" },
      { title: "Day-15 (Exercise)", topic: "JS practice", path: "5_JS/Day-16/Exercise/index.html", wrapInViewer: true },
      { title: "Day-16", topic: "Fetch & promises", path: "5_JS/Day-17/index.html", wrapInViewer: true },
      { title: "Day-17", topic: "Async/await", path: "5_JS/Day-18/index.html" },
      { title: "Day-18", topic: "LocalStorage", path: "5_JS/Day-19/index.html" }
    ]
  },
  {
    number: "18",
    title: "Frontend – React & SQL",
    track: "frontend",
    group: "frontend",
    items: [
      { title: "React Day 1", topic: "Assignment PDF", path: "6_React/Day-1/assignment.pdf", newTab: true },
      { title: "React Day 2", topic: "Vite & React", path: "6_React/Day-2/index.html" },
      { title: "React Day-3", topic: "JSX & props", path: "6_React/Day-3/index.html" },
      { title: "React Day-4", topic: "State & events", path: "6_React/Day-4/index.html" },
      { title: "React Day-5", topic: "Conditional UI", path: "6_React/Day-5/index.html" },
      { title: "React Day-6", topic: "Lists & keys", path: "6_React/Day-6/index.html" },
      { title: "SQL Day 1", topic: "Employee & product SQL", path: "7_SQL/Day-1/index.html" }
    ]
  },
  {
    number: "19",
    title: "Frontend – Projects & Tests",
    track: "frontend",
    group: "frontend",
    items: [
      { title: "Music Webpage", topic: "HTML, CSS, Bootstrap & Tailwind", path: "project/website1/index.html" },
      { title: "IT 2030 Webpage", topic: "Tailwind UI + login", path: "project/website2/index.html", wrapInViewer: true },
      { title: "Tailwind Showcase", topic: "Day 2 project", path: "4_TailWind/project/index.html" },
      { title: "First Test", topic: "PDF (01/08/2026)", path: "TEST/01-08-2026/Assignment/test.pdf" },
      { title: "Second Test", topic: "Practical (31/08/2026)", path: "TEST/29-08-2026/index.html" }
    ]
  }
];

(function initPortfolio() {
  const context = document.body.dataset.portalContext || "java";
  const depth = Number(document.body.dataset.baseDepth || "0");
  const defaultFilter = document.body.dataset.defaultFilter || "java-core";
  const up = depth === 1 ? "../" : "";

  let javaPrefix = context === "java" ? up : `${up}../Backend-Class/Java/Assignment/files/`;
  let fePrefix = context === "frontend" ? up : `${up}../../../../frontend-class/`;

  const applyResolvedLinks = () => {
    document.querySelectorAll("[data-java-href]").forEach((el) => {
      el.setAttribute("href", javaPrefix + el.dataset.javaHref);
    });
    document.querySelectorAll("[data-fe-href]").forEach((el) => {
      el.setAttribute("href", fePrefix + el.dataset.feHref);
    });
  };

  const escapeHtml = (str) =>
    String(str)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;");

  // 1. Theme toggle with localStorage persistence
  const initTheme = () => {
    const root = document.documentElement;
    const btn = document.getElementById("theme");
    if (!btn) return;

    const saved = localStorage.getItem("surya-theme");
    if (saved === "dark" || saved === "light") {
      root.setAttribute("data-theme", saved);
    }

    const syncLabel = () => {
      const dark = getComputedStyle(root).getPropertyValue("--bg").trim() === "#14122b";
      btn.textContent = dark ? "light" : "dark";
    };

    syncLabel();
    btn.addEventListener("click", () => {
      const dark = getComputedStyle(root).getPropertyValue("--bg").trim() === "#14122b";
      const next = dark ? "light" : "dark";
      root.setAttribute("data-theme", next);
      localStorage.setItem("surya-theme", next);
      syncLabel();
    });
  };

  // 2. Interactive Ingredients Pot
  let cookFn = () => {};
  const initKitchen = () => {
    const shelf = document.getElementById("shelf");
    const pt = document.getElementById("potTags");
    const vd = document.getElementById("verdict");
    const pot = document.getElementById("pot");
    const potMatches = document.getElementById("potMatches");
    const clearBtn = document.getElementById("clear");
    if (!shelf || !pt || !vd || !pot) return;

    const inPot = new Set(["Core Java", "React"]);

    ING.forEach((item) => {
      const li = document.createElement("li");
      const b = document.createElement("button");
      b.className = "ing";
      b.type = "button";
      b.textContent = item.n;
      b.setAttribute("aria-pressed", "false");
      b.addEventListener("click", () => {
        if (inPot.has(item.n)) inPot.delete(item.n);
        else inPot.add(item.n);
        cookFn();
        pot.classList.remove("bump");
        void pot.offsetWidth;
        pot.classList.add("bump");
      });
      li.append(b);
      shelf.append(li);
    });

    cookFn = () => {
      [...shelf.querySelectorAll("button")].forEach((b, k) => {
        b.setAttribute("aria-pressed", String(inPot.has(ING[k].n)));
      });
      pt.innerHTML = [...inPot].map((n) => `<li>${escapeHtml(n)}</li>`).join("");
      const sel = ING.filter((i) => inPot.has(i.n));
      const be = sel.some((i) => i.s === "be");
      const fe = sel.some((i) => i.s === "fe");

      vd.textContent = !sel.length
        ? "The pot is empty."
        : be && fe
          ? "Server and browser in one pot. That’s a full stack app."
          : be
            ? "All server so far. Add something that runs in the browser."
            : fe
              ? "All browser so far. Add something that runs on the server."
              : "Good for any app. Add a language to cook with.";

      if (potMatches) {
        const links = sel
          .filter((i) => i.match)
          .map((i) => {
            const href = (i.match.type === "java" ? javaPrefix : fePrefix) + i.match.path;
            return `<a href="${href}">${escapeHtml(i.match.label)} &rarr;</a>`;
          });
        potMatches.innerHTML = links.join("");
      }
    };

    if (clearBtn) {
      clearBtn.addEventListener("click", () => {
        inPot.clear();
        cookFn();
      });
    }

    cookFn();
  };

  // 3. Interactive Learning Journey (Filter + Search)
  let renderJourneyFn = () => {};
  const initJourney = () => {
    const listEl = document.getElementById("journey-list");
    if (!listEl) return;

    const filterBtns = document.querySelectorAll("[data-journey-filter]");
    const searchInput = document.getElementById("journey-search");
    let activeFilter = defaultFilter;
    let searchQuery = "";

    renderJourneyFn = () => {
      const q = searchQuery.trim().toLowerCase();
      const filtered = LEARNING_JOURNEY.map((mod) => {
        const matchGroup =
          activeFilter === "all" ||
          (activeFilter === "java-all" && mod.track === "java") ||
          mod.group === activeFilter;

        if (!matchGroup && !q) return null;

        const items = mod.items.filter((it) => {
          if (!q) return true;
          return (
            it.title.toLowerCase().includes(q) ||
            it.topic.toLowerCase().includes(q) ||
            mod.title.toLowerCase().includes(q) ||
            mod.number.toLowerCase().includes(q)
          );
        });

        if (!items.length) return null;
        return { ...mod, items };
      }).filter(Boolean);

      if (!filtered.length) {
        listEl.innerHTML = `<div class="fact">No matching assignments for "${escapeHtml(searchQuery)}".</div>`;
        return;
      }

      listEl.innerHTML = filtered
        .map((mod, idx) => {
          const isOpen = idx < 2 || q.length > 0 || activeFilter === "java-core" ? " open" : "";
          const isJava = mod.track === "java";
          const allBtn = isJava
            ? `<div class="tile-links"><a class="btn btn-sm btn-outline" href="${javaPrefix}${mod.viewerPath}">Open full ${escapeHtml(mod.title)} viewer &rarr;</a></div>`
            : "";

          return `
            <details class="tile"${isOpen}>
              <summary>
                <div>
                  <h3>${escapeHtml(mod.number)}. ${escapeHtml(mod.title)}</h3>
                  <small>${mod.items.length} ${mod.items.length === 1 ? "assignment" : "assignments"}</small>
                </div>
              </summary>
              <div class="more">
                <div class="journey-item-list">
                  ${mod.items
                    .map((it, itemIdx) => {
                      const href = isJava
                        ? `${javaPrefix}${mod.viewerPath}${it.hash}`
                        : it.wrapInViewer
                          ? `${fePrefix}index/viewer.html?m=${encodeURIComponent(mod.number)}&i=${itemIdx}`
                          : `${fePrefix}${it.path}`;
                      const target = !isJava && !it.wrapInViewer && it.newTab ? ' target="_blank" rel="noopener noreferrer"' : "";
                      const actionLabel = isJava ? "View Source Code &rarr;" : "View Project &rarr;";
                      return `
                        <a class="journey-item-link" href="${href}"${target}>
                          <div>
                            <strong>${escapeHtml(it.title)}</strong><br>
                            <span>${escapeHtml(it.topic)}</span>
                          </div>
                          <em>${actionLabel}</em>
                        </a>`;
                    })
                    .join("")}
                </div>
                ${allBtn}
              </div>
            </details>`;
        })
        .join("");
    };

    filterBtns.forEach((btn) => {
      btn.addEventListener("click", () => {
        activeFilter = btn.dataset.journeyFilter;
        filterBtns.forEach((b) => {
          const active = b === btn;
          b.classList.toggle("is-active", active);
          b.setAttribute("aria-pressed", String(active));
        });
        renderJourneyFn();
      });
    });

    if (searchInput) {
      searchInput.addEventListener("input", (e) => {
        searchQuery = e.target.value;
        renderJourneyFn();
      });
    }
  };

  // 4. Populate Contact Links + Back-to-Top + Active Nav
  const initContactAndNav = () => {
    const lk = document.getElementById("links");
    if (lk) {
      [
        ["email", "Email", (v) => "mailto:" + v],
        ["github", "GitHub", (v) => v],
        ["linkedin", "LinkedIn", (v) => v]
      ].forEach(([k, n, f]) => {
        if (!LINKS[k]) return;
        const a = document.createElement("a");
        a.href = f(LINKS[k]);
        a.textContent = n;
        if (k !== "email") {
          a.target = "_blank";
          a.rel = "noopener noreferrer";
        }
        lk.append(a);
      });
    }

    const backTop = document.getElementById("backTop");
    if (backTop) {
      window.addEventListener(
        "scroll",
        () => {
          backTop.classList.toggle("is-visible", window.scrollY > 360);
        },
        { passive: true }
      );
      backTop.addEventListener("click", () => {
        window.scrollTo({ top: 0, behavior: "smooth" });
      });
    }
  };

  // 5. Resolve cross-repo paths locally vs GitHub Pages
  const resolveEnvironmentPrefixes = () => {
    const refresh = () => {
      applyResolvedLinks();
      renderJourneyFn();
      cookFn();
    };

    if (window.location.hostname.endsWith("github.io")) {
      if (context === "java") fePrefix = window.location.origin + "/frontendclass/";
      else javaPrefix = window.location.origin + "/BackendCourse/";
      refresh();
      return;
    }

    refresh();

    if (window.location.protocol.startsWith("http")) {
      const probeUrl = context === "java" ? `${fePrefix}index.html` : `${javaPrefix}index.html`;
      fetch(probeUrl, { method: "HEAD" })
        .then((res) => {
          if (res.ok) return;
          if (context === "java") fePrefix = "https://suryav1980.github.io/frontendclass/";
          else javaPrefix = "https://suryav1980.github.io/BackendCourse/";
          refresh();
        })
        .catch(() => {
          if (context === "java") fePrefix = "https://suryav1980.github.io/frontendclass/";
          else javaPrefix = "https://suryav1980.github.io/BackendCourse/";
          refresh();
        });
    }
  };

  initTheme();
  initKitchen();
  initJourney();
  initContactAndNav();
  resolveEnvironmentPrefixes();
})();
