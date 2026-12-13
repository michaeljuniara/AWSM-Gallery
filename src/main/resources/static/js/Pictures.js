let currentPicId = null;

async function openPopup(id, description, ownerId) {
    currentPicId = id;
    const popup = document.querySelector("#image-popup");
    const userId = popup.dataset.userId;
    const role = (popup.dataset.role || "").toUpperCase();
    const canEdit = userId && (Number(userId) === ownerId || role === "ADMIN");

    document.querySelector("#popup-img").src = "/images/" + id;
    document.querySelector("#popup-desc").value = description;
    document.querySelector("#popup-desc").readOnly = !canEdit;
    document.querySelector("#popup-actions").style.display = canEdit ? "block" : "none";

    const res = await fetch("/pictures/" + id + "/tags");
    const picTags = await res.json();
    const tagIds = [];
    for (let i = 0; i < picTags.length; i++) {
        tagIds.push(picTags[i].tagID);
    }

    const checkboxes = document.querySelectorAll("#popup-tags input[type='checkbox']");
    for (let i = 0; i < checkboxes.length; i++) {
        checkboxes[i].checked = tagIds.includes(Number(checkboxes[i].value));
        checkboxes[i].disabled = !canEdit;
    }

    popup.style.display = "flex";
}

function closePopup() {
    document.querySelector("#image-popup").style.display = "none";
}

function openUploadPopup() {
    const userId = document.querySelector("#image-popup").dataset.userId;
    if (!userId) {
        window.location.href = "/auth";
        return;
    }
    document.querySelector("#upload-popup").style.display = "flex";
}

function closeUploadPopup() {
    document.querySelector("#upload-popup").style.display = "none";
}

function validateUpload(form) {
    const file = form.querySelector("input[name='file']").files[0];
    const desc = form.querySelector("textarea[name='description']").value.trim();

    if (!file || !file.type.startsWith("image/")) {
        alert("File harus berupa gambar");
        return false;
    }
    if (!desc) {
        alert("Deskripsi tidak boleh kosong");
        return false;
    }
    return true;
}

function openTagPopup() {
    document.querySelector("#tag-popup").style.display = "flex";
}

function closeTagPopup() {
    document.querySelector("#tag-popup").style.display = "none";
}

function applyTagSearch() {
    const mainForm = document.querySelector(".search-tools");
    const oldTags = mainForm.querySelectorAll("input.dynamic-tag");
    for (let i = 0; i < oldTags.length; i++) {
        oldTags[i].remove();
    }

    const checked = document.querySelectorAll("#tag-popup input[type='checkbox']:checked");
    for (let i = 0; i < checked.length; i++) {
        const hidden = document.createElement("input");
        hidden.type = "hidden";
        hidden.name = "tags";
        hidden.value = checked[i].value;
        hidden.classList.add("dynamic-tag");
        mainForm.appendChild(hidden);
    }

    closeTagPopup();
    mainForm.submit();
}

async function updatePicture() {
    const description = document.querySelector("#popup-desc").value.trim();
    if (!description) {
        alert("Deskripsi tidak boleh kosong");
        return;
    }

    const tags = [];
    const checked = document.querySelectorAll("#popup-tags input[type='checkbox']:checked");
    for (let i = 0; i < checked.length; i++) {
        tags.push(Number(checked[i].value));
    }

    const res = await fetch("/pictures/update", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id: currentPicId, description, tags })
    });
    const data = await res.json();

    if (res.ok && data.success) {
        location.reload();
    } else {
        alert(data.error || "Gagal update");
    }
}

async function deletePicture() {
    const res = await fetch("/pictures/delete", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id: currentPicId })
    });
    const data = await res.json();

    if (res.ok && data.success) {
        window.location.href = data.redirect || "/pictures";
    } else {
        alert(data.error || "Gagal hapus");
    }
}