// Mobile nav toggle
const navToggle = document.querySelector('.nav-toggle');
const siteNav = document.querySelector('#site-nav');
if (navToggle && siteNav) {
  navToggle.addEventListener('click', () => {
    const isOpen = siteNav.classList.toggle('open');
    navToggle.setAttribute('aria-expanded', String(isOpen));
  });
}

// Mega menu open/close
const megaParents = document.querySelectorAll('.has-mega');
megaParents.forEach((li) => {
  const btn = li.querySelector('button');
  const mega = li.querySelector('.mega');
  if (!btn || !mega) return;
  let open = false;
  const setOpen = (v) => {
    open = v; li.classList.toggle('open', v); btn.setAttribute('aria-expanded', String(v));
  };
  btn.addEventListener('click', () => setOpen(!open));
  li.addEventListener('mouseleave', () => setOpen(false));
});

// IntersectionObserver for reveal animations
const observer = new IntersectionObserver((entries, obs) => {
  entries.forEach((entry) => {
    if (entry.isIntersecting) {
      entry.target.classList.add('in');
      obs.unobserve(entry.target);
    }
  });
}, { threshold: 0.15 });

document.querySelectorAll('[data-animate]').forEach((el) => observer.observe(el));

// Count-up stats when visible
function animateCount(el) {
  const target = Number(el.getAttribute('data-count') || '0');
  const duration = 1200;
  const start = performance.now();
  function tick(now) {
    const p = Math.min(1, (now - start) / duration);
    const val = Math.floor(p * target);
    el.textContent = val.toLocaleString();
    if (p < 1) requestAnimationFrame(tick);
  }
  requestAnimationFrame(tick);
}

const statObserver = new IntersectionObserver((entries, obs) => {
  entries.forEach((entry) => {
    if (entry.isIntersecting) {
      const num = entry.target.querySelector('.num');
      if (num) animateCount(num);
      obs.unobserve(entry.target);
    }
  });
}, { threshold: 0.4 });

document.querySelectorAll('.stat').forEach((el) => statObserver.observe(el));

// Footer year
const yearEl = document.getElementById('year');
if (yearEl) yearEl.textContent = String(new Date().getFullYear());
