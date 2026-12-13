let currentPicId = null;

function openPopup(id, description) {
    currentPicId = id;
    document.querySelector("#popup-img").src = "/pictures/image/" + id;
    document.querySelector("#popup-desc").value = description;
    document.querySelector("#image-popup").style.display = "flex";
}

function openUploadPopup() {
    document.querySelector("#upload-popup").style.display = "flex";
}

function closeUploadPopup() {
    document.querySelector("#upload-popup").style.display = "none";
}

async function updatePicture(tags = []) {
    const description = document.querySelector("#popup-desc").value;

    const res = await fetch("/pictures/update", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id: currentPicId, description, tags })
    });
    const data = await res.json();

    if (res.ok && data.success) {
        location.reload();
    } else {
        alert(data.error || "Terjadi kesalahan saat update");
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
        alert(data.error || "Terjadi kesalahan saat menghapus");
    }
}