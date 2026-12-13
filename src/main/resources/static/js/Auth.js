// register credentials DOM
const registerDOMPrefix = "#register-form ";
const rEmail = document.querySelector(registerDOMPrefix+"input[name=email]");
const rPassword = document.querySelector(registerDOMPrefix+"input[name=password]");
const rUsername = document.querySelector(registerDOMPrefix+"input[name=username]");
const rFullname = document.querySelector(registerDOMPrefix+"input[name=fullname]");


// login credentials DOM
const loginDOMPrefix = "#login-form ";
const lEmail = document.querySelector(loginDOMPrefix+"input[name=email]");
const lPassword = document.querySelector(loginDOMPrefix+"input[name=password]");

console.log(rPassword);
// rEmail.style = "background-color=red;";
function checkEmail(emailDOM){
    if (emailDOM.validity.valueMissing) {
        emailDOM.setCustomValidity("Please fill in your chosen e-mail.");
    }
    else if (emailDOM.validity.typeMismatch) {
        emailDOM.setCustomValidity("Please fill in a valid e-mail.");
    }else {
        emailDOM.setCustomValidity("");
    }
}

function checkPassword(passwordDOM){
    if (passwordDOM.validity.valueMissing) {
        passwordDOM.setCustomValidity("Please fill in a password.");
    }
    else if (passwordDOM.validity.tooShort) {
        passwordDOM.setCustomValidity("Password is too short. Pick a longer password.");
    }else {
        passwordDOM.setCustomValidity("");
    }
}

function checkUsername(usernameDOM){
    if (usernameDOM.validity.valueMissing) {
        usernameDOM.setCustomValidity("Please fill in a username.");
    }
    else if (usernameDOM.validity.tooShort) {
        usernameDOM.setCustomValidity("Username is too short. Pick a longer username.");
    }else {
        usernameDOM.setCustomValidity("");
    }
}

function checkFullname(fullnameDOM){
    if (fullnameDOM.validity.valueMissing) {
        fullnameDOM.setCustomValidity("Please fill in your full name.");
    }else {
        fullnameDOM.setCustomValidity("");
    }
}
// rEmail.addEventListener("input", (event) => {
//   if (rEmail.validity.typeMismatch) {
//     rEmail.setCustomValidity("I am expecting an email address!");
//   } else {
//     rEmail.setCustomValidity("");
//   }
// });

//custom validation for register
rEmail.addEventListener("input", e =>{
    checkEmail(rEmail)
});
rPassword.addEventListener("input", e =>{
    checkPassword(rPassword)
});
rUsername.addEventListener("input", e =>{
    checkUsername(rUsername)
});
rFullname.addEventListener("input", e =>{
    checkFullname(rFullname)
});

//custom validation for login
lEmail.addEventListener("input", e =>{
    checkEmail(lEmail)
});

lPassword.addEventListener("input", e =>{
    checkPassword(lPassword)
});