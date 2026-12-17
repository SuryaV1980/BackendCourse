/**
 * Shared 2-Column Workspace Layout & Theme Sync for All Java Project Viewers
 */
(function initViewerWorkspace() {
  const root = document.documentElement;
  const saved = localStorage.getItem("surya-theme");
  if (saved === "dark" || saved === "light") {
    root.setAttribute("data-theme", saved);
  }

  const escapeHtml = (str) =>
    String(str)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;");

  document.addEventListener("DOMContentLoaded", () => {
    // 1. Add theme toggle button to top-nav
    const topNav = document.querySelector(".top-nav");
    if (topNav && !document.getElementById("theme")) {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.id = "theme";
      btn.className = "theme-toggle";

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

      topNav.appendChild(btn);
    }

    // 2. Transform tabs + program views into 2-column split workspace
    const container = document.querySelector(".container");
    const tabsWrapper = document.querySelector(".tabs-wrapper");
    const programViews = Array.from(document.querySelectorAll(".program-view"));
    if (!container || !tabsWrapper || !programViews.length) return;

    const summaryCards = Array.from(document.querySelectorAll(".summary-grid .summary-card"));
    const summaryGrid = document.querySelector(".summary-grid");
    if (summaryGrid) summaryGrid.classList.add("is-merged-into-sidebar");

    const tabBtns = Array.from(tabsWrapper.querySelectorAll(".tab-btn"));
    tabBtns.forEach((btn, idx) => {
      const rawText = btn.textContent.replace(/\s+/g, " ").trim();
      const summaryCard = summaryCards[idx];
      let badgeText = "";
      let titleText = rawText;
      let subText = "";

      const prefixMatch = rawText.match(/^([A-Za-z0-9]{1,3})\.\s*(.+)$/);
      if (prefixMatch) {
        badgeText = prefixMatch[1];
        titleText = prefixMatch[2];
      } else {
        badgeText = String(idx + 1).padStart(2, "0");
      }

      if (summaryCard) {
        const qNum = summaryCard.querySelector(".q-num");
        const qDesc = summaryCard.querySelector(".q-desc");
        if (qNum && !prefixMatch) {
          const m = qNum.textContent.trim().match(/([A-Za-z0-9]+)$/);
          if (m) badgeText = m[1];
        }
        if (qDesc) subText = qDesc.textContent.trim();
      } else if (programViews[idx]) {
        const infoP = programViews[idx].querySelector(".info-card p");
        if (infoP) {
          subText = infoP.textContent.replace(/^(Task|Concept|Goal):\s*/i, "").trim();
        }
      }

      btn.innerHTML = `
        <span class="topic-badge topic-badge--${idx % 3}">${escapeHtml(badgeText)}</span>
        <span class="topic-meta">
          <span class="topic-title">${escapeHtml(titleText)}</span>
          ${subText ? `<span class="topic-sub">${escapeHtml(subText)}</span>` : ""}
        </span>
      `;
    });

    // Move Copy / Download buttons cleanly below each code block (matching screenshot)
    document.querySelectorAll(".code-window").forEach((cw) => {
      const actions = cw.querySelector(".window-actions");
      if (!actions) return;
      actions.classList.add("code-footer-actions");
      cw.appendChild(actions);
    });

    // Build split wrapper and move tabsWrapper + programViews inside
    const split = document.createElement("div");
    split.className = "workspace-split";
    const stage = document.createElement("div");
    stage.className = "workspace-stage";

    tabsWrapper.parentNode.insertBefore(split, tabsWrapper);
    split.appendChild(tabsWrapper);
    split.appendChild(stage);
    programViews.forEach((pv) => stage.appendChild(pv));
  });
})();
