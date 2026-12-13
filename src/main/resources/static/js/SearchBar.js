const checkbox = document.querySelector("input[type='checkbox']");
const radio = document.querySelectorAll("input[type='radio']");
const ascIn = document.querySelector("input[name='asc']");
const ascBtn = document.querySelector("button[name='asc']");
const popupBtn = document.querySelector(".popup-trigger");
const overlay = document.querySelector(".Overlay");
let i;
let sort = false;
let asc = true;

if (checkbox) checkbox.addEventListener("change", () => {
    sort = !sort;
    if (sort)
    {
        ascIn.setAttribute("name", "asc");
        if (radio) radio[0].checked = true;
    }
    else
    {
        for (i = 0; i < radio.length; i++) radio[i].checked = false;
        ascIn.removeAttribute("name");
    }
});

for (i = 0; i < radio.length; i++)
{
    radio[i].addEventListener("change", () => {
        sort = true;
        checkbox.checked = true;
    });
}

if (ascBtn) ascBtn.addEventListener("click", (e) => {
    e.preventDefault();
    if (!sort)
    {
        sort = true;
        checkbox.checked = true;
        if (radio) radio[0].checked = true;
        ascIn.setAttribute("name", "asc");
    }

    asc = !asc;
    ascIn.setAttribute("value", asc);
    ascBtn.textContent = asc ? "Ascending" : "Descending";
});

if (popupBtn) popupBtn.addEventListener("click", (e) => {
    e.preventDefault();
    overlay.classList.remove("hidden");
});

if (overlay) overlay.querySelector(".close-button").addEventListener("click", () => {
    overlay.classList.add("hidden");
});