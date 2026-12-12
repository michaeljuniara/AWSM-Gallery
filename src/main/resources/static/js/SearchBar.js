const checkbox = document.querySelector("input[type='checkbox']");
const radio = document.querySelectorAll("input[type='radio']");
const ascIn = document.querySelector("input[name='asc']");
const ascBtn = document.querySelector("button[name='asc']");
let i;
let sort = false;
let asc = true;

checkbox.addEventListener("change", () => {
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

ascBtn.addEventListener("click", (e) => {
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