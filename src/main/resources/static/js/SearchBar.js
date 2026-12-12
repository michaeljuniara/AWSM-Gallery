const checkbox = document.querySelector("input[type='checkbox']");
const radio = document.querySelectorAll("input[type='radio']");
const ascBtn = document.querySelector("button[name='asc']");
let i;
let sort = false;
let asc = true;

console.log(checkbox);
console.log(radio);
console.log(ascBtn);

checkbox.addEventListener("change", () => {
    sort = !sort;
    console.log(sort);
    if (sort)
    {
        ascBtn.setAttribute("name", "asc");
        if (radio) radio[0].checked = true;
    }
    else
    {
        for (i = 0; i < radio.length; i++) radio[i].checked = false;
        ascBtn.removeAttribute("name");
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
    }

    asc = !asc;
    ascBtn.setAttribute("asc", asc);
    ascBtn.textContent = asc ? "Ascending" : "Descending";
});