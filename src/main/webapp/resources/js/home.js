
(function () {
  const form = document.getElementById("searchForm");
  if (!form) return;

  const from = document.getElementById("from");
  const to = document.getElementById("to");
  const clientErr = document.getElementById("clientErr");

  function show(msg) {
    clientErr.textContent = msg || "";
    clientErr.style.display = msg ? "block" : "none";
  }

  form.addEventListener("submit", function (e) {
    const f = (from.value || "").trim();
    const t = (to.value || "").trim();
    if (!f || !t) {
      e.preventDefault();
      show("Please enter both Source and Destination.");
      return;
    }
    show("");
  });
})();
