// Responsive navbar toggle
const burger = document.querySelector('.burger');
const navLinks = document.querySelector('.nav-links');
const navLinkEls = document.querySelectorAll('.nav-link');

burger.addEventListener('click', () => {
  navLinks.classList.toggle('open');
});

// Smooth scroll and active nav link
navLinkEls.forEach(link => {
  link.addEventListener('click', (e) => {
    e.preventDefault();
    document.querySelector(link.getAttribute('href')).scrollIntoView({behavior: 'smooth'});
    navLinks.classList.remove('open');
    setActiveLink(link);
  });
});

function setActiveLink(active) {
  navLinkEls.forEach(link => link.classList.remove('active'));
  active.classList.add('active');
}

// Animated typing effect
const typedStrings = ["Full Stack devloper Developer", "Java Developer", "DSA Enthusiast", "Learner"];
const typingEl = document.querySelector('.animated-typing');
let tsIndex = 0, charIndex = 0, isDeleting = false;

function typeEffect() {
  if (!typingEl) return;
  let current = typedStrings[tsIndex];
  if (isDeleting) {
    typingEl.textContent = current.substring(0, charIndex--);
    if (charIndex < 0) {
      isDeleting = false;
      tsIndex = (tsIndex + 1) % typedStrings.length;
      setTimeout(typeEffect, 800);
    } else {
      setTimeout(typeEffect, 30);
    }
  } else {
    typingEl.textContent = current.substring(0, charIndex++);
    if (charIndex > current.length) {
      isDeleting = true;
      setTimeout(typeEffect, 1000);
    } else {
      setTimeout(typeEffect, 70);
    }
  }
}
typeEffect();

// Scroll to top button
const scrollBtn = document.getElementById('scrollToTopBtn');
window.onscroll = function() {
  scrollBtn.style.display = (document.body.scrollTop > 350 || document.documentElement.scrollTop > 350) ? 'block' : 'none';
};
scrollBtn.onclick = () => {
  window.scrollTo({top: 0, behavior: 'smooth'});
};

// Profile image upload & preview
const imgUpload = document.getElementById('img-upload');
const profileImg = document.getElementById('profile-img');
imgUpload.addEventListener('change', function(event) {
  const file = event.target.files[0];
  if (file && file.type.startsWith('image/')) {
    const reader = new FileReader();
    reader.onload = function(e) {
      profileImg.src = e.target.result;
      // Optionally, save to localStorage for persistence
      localStorage.setItem('profileImg', e.target.result);
    };
    reader.readAsDataURL(file);
  }
});
// Load persisted image from localStorage
window.addEventListener('DOMContentLoaded', () => {
  const imgData = localStorage.getItem('profileImg');
  if (imgData) profileImg.src = imgData;
});