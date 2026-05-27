const navToggle = document.querySelector(".nav-toggle");
const siteNav = document.querySelector(".site-nav");

if (navToggle && siteNav) {
    navToggle.addEventListener("click", () => {
        const isOpen = siteNav.classList.toggle("open");
        navToggle.setAttribute("aria-expanded", String(isOpen));
    });
}

document.querySelectorAll("[data-video-check]").forEach((video) => {
    const fallback = document.querySelector(video.dataset.videoCheck);
    if (!fallback) {
        return;
    }

    video.addEventListener("error", () => {
        fallback.classList.add("visible");
    });

    const source = video.querySelector("source");
    if (!source || !source.getAttribute("src")) {
        fallback.classList.add("visible");
    }
});

document.querySelectorAll("[data-current-year]").forEach((element) => {
    element.textContent = new Date().getFullYear();
});
