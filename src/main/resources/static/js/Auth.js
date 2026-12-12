// const registerForm = document.querySelector("#register-form");
// const loginForm = document.querySelector("#login-form");

// document.querySelector("#register-button").addEventListener("click", async () =>
// {
//     const data = Object.fromEntries(new FormData(registerForm).entries());
//     await fetch("/auth/register", {
//         method: "POST",
//         headers: {
//         "Content-Type": "application/json",
//         },
//         body: JSON.stringify(data)
//     });
// });

// document.querySelector("#login-button").addEventListener("click", async () =>
// {
//     const data = Object.fromEntries(new FormData(loginForm).entries());
//     const res = await fetch("/auth/login", {
//         method: "POST",
//         headers: {
//         "Content-Type": "application/json",
//         },
//         body: JSON.stringify(data)
//     });
//     const success = await res.json();

//     window.location.href = success ? "/auth/pictures" : "/auth";
// });