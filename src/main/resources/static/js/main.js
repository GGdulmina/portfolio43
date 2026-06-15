/**
 * main.js — Functional JavaScript only.
 *
 * WHY THIS FILE EXISTS:
 * CSS handles all visual effects (glow, fade, hover transitions).
 * This file handles FUNCTIONAL behavior that CSS cannot do:
 *   1. Mobile nav toggle (show/hide menu on hamburger click)
 *   2. Active nav link detection based on current URL
 *   3. Scroll-based sidebar section highlighting
 *
 * RULE: No animation code here. No style manipulation for aesthetics.
 * If you find yourself writing element.style.color in here, stop
 * and move it to CSS instead.
 *
 * RULE: const/let only. Never var.
 * RULE: addEventListener only. Never inline onclick="...".
 */

// Run only after DOM is fully loaded
document.addEventListener('DOMContentLoaded', () => {

  // ============================================================
  // 1. MOBILE NAV TOGGLE
  // WHY: CSS can't open/close menus based on click events alone.
  //      This is legitimate JavaScript for functional behavior.
  // ============================================================
  const navToggle = document.getElementById('nav-toggle');
  const navLinks  = document.getElementById('nav-links');

  if (navToggle && navLinks) {
    navToggle.addEventListener('click', () => {
      const isOpen = navLinks.classList.toggle('open');
      navToggle.classList.toggle('open', isOpen);
      // ARIA: tell screen readers whether the menu is expanded
      navToggle.setAttribute('aria-expanded', isOpen.toString());
    });

    // Close mobile nav when any link is clicked
    navLinks.querySelectorAll('.nav-link').forEach(link => {
      link.addEventListener('click', () => {
        navLinks.classList.remove('open');
        navToggle.classList.remove('open');
        navToggle.setAttribute('aria-expanded', 'false');
      });
    });

    // Close mobile nav when clicking outside of it
    document.addEventListener('click', (e) => {
      if (!navToggle.contains(e.target) && !navLinks.contains(e.target)) {
        navLinks.classList.remove('open');
        navToggle.classList.remove('open');
        navToggle.setAttribute('aria-expanded', 'false');
      }
    });
  }

  // ============================================================
  // 2. ACTIVE SIDEBAR NAV HIGHLIGHT ON SCROLL (Projects page)
  // Detects which section is in view and highlights the matching
  // sidebar link using IntersectionObserver (no scroll event needed).
  // WHY: IntersectionObserver is more performant than scroll events.
  //      scroll events fire constantly; IntersectionObserver only fires
  //      when elements cross the viewport boundary.
  // ============================================================
  const sections = document.querySelectorAll('section[id]');
  const sidebarLinks = document.querySelectorAll('.sidebar-nav-link[href^="#"]');

  if (sections.length > 0 && sidebarLinks.length > 0) {
    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach(entry => {
          if (entry.isIntersecting) {
            const id = entry.target.getAttribute('id');
            sidebarLinks.forEach(link => {
              link.classList.toggle(
                'active',
                link.getAttribute('href') === `#${id}`
              );
            });
          }
        });
      },
      {
        // Trigger when section is 20% into viewport
        threshold: 0.2,
        rootMargin: '-60px 0px 0px 0px' // account for sticky nav height
      }
    );

    sections.forEach(section => observer.observe(section));
  }

  // ============================================================
  // 3. SKILL BAR ANIMATION TRIGGER
  // The CSS @keyframes fillBar animates skill bars from 0 to their
  // target width. We use IntersectionObserver to only start the
  // animation when the skills section scrolls into view, so it
  // doesn't play while offscreen.
  // ============================================================
  const skillBars = document.querySelectorAll('.skill-level-fill');

  if (skillBars.length > 0) {
    const skillObserver = new IntersectionObserver(
      (entries) => {
        entries.forEach(entry => {
          if (entry.isIntersecting) {
            // Add the animation class once in view
            entry.target.style.animationPlayState = 'running';
            // Unobserve — animation only needs to trigger once
            skillObserver.unobserve(entry.target);
          }
        });
      },
      { threshold: 0.5 }
    );

    skillBars.forEach(bar => {
      // Pause animation initially — play when scrolled into view
      bar.style.animationPlayState = 'paused';
      skillObserver.observe(bar);
    });
  }

  // ============================================================
  // 4. COPY EMAIL TO CLIPBOARD (contact page)
  // Provides a small UX improvement — click the email to copy it.
  // ============================================================
  const emailLinks = document.querySelectorAll('a[href^="mailto:"]');

  emailLinks.forEach(link => {
    link.addEventListener('click', (e) => {
      // Only intercept if Clipboard API is available
      if (navigator.clipboard) {
        e.preventDefault();
        const email = link.href.replace('mailto:', '');

        navigator.clipboard.writeText(email).then(() => {
          // Show temporary "Copied!" feedback
          const original = link.textContent;
          link.textContent = 'Copied!';
          link.style.color = 'var(--success)';

          setTimeout(() => {
            link.textContent = original;
            link.style.color = '';
          }, 1800);
        }).catch(() => {
          // If clipboard fails, let the default mailto: behavior run
          window.location.href = link.href;
  });

  // ============================================================
  // 5. CONTACT FORM MAILTO SUBMISSION (GET METHOD)
  // ============================================================
  const contactForm = document.getElementById('contact-email-form');
  if (contactForm) {
    contactForm.addEventListener('submit', (e) => {
      e.preventDefault();

      const nameVal = document.getElementById('name').value.trim();
      const emailVal = document.getElementById('email').value.trim();
      const subjectVal = document.getElementById('subject').value.trim();
      const messageVal = document.getElementById('message').value.trim();

      if (!nameVal || !emailVal || !subjectVal || !messageVal) {
        alert('Please fill out all fields.');
        return;
      }

      const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
      if (!emailPattern.test(emailVal)) {
        alert('Please enter a valid email address.');
        return;
      }

      const body = `Name: ${nameVal}\nEmail: ${emailVal}\n\nMessage:\n${messageVal}`;
      const mailtoUrl = `mailto:dulminahasith43@gmail.com?subject=${encodeURIComponent(subjectVal)}&body=${encodeURIComponent(body)}`;

      window.location.href = mailtoUrl;
    });
  }

});