document.addEventListener('DOMContentLoaded', function () {
    const tablist = document.querySelector('.tabs[role="tablist"]');
    if (!tablist) return;

    const buttons = Array.from(tablist.querySelectorAll('.tab-btn[data-tab]'));
    const panels = {
      upcoming: document.getElementById('panel-upcoming'),
      completed: document.getElementById('panel-completed')
    };

    function setActive(name) {
      buttons.forEach(function (btn) {
        const isActive = (btn.dataset.tab === name);
        btn.classList.toggle('active', isActive);
        btn.setAttribute('aria-selected', isActive ? 'true' : 'false');
      });

      Object.keys(panels).forEach(function (key) {
        const panel = panels[key];
        if (!panel) return;
        panel.hidden = (key !== name);
      });
    }

    const defaultTab = tablist.getAttribute('data-default-tab') || 'upcoming';
    const defaultEnabled = buttons.find(b => b.dataset.tab === defaultTab && !b.disabled);
    const firstEnabled = buttons.find(b => !b.disabled);
    const initial = (defaultEnabled || firstEnabled || buttons[0]).dataset.tab;

    setActive(initial);

    buttons.forEach(function (btn) {
      btn.addEventListener('click', function () {
        if (btn.disabled) return;
        setActive(btn.dataset.tab);
      });
    });
  });