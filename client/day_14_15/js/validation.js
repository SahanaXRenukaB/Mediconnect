function login() {

    let username = document.getElementById("loginUsername").value.trim();
    let password = document.getElementById("loginPassword").value;

    if (username === "" || password === "") {
        alert("All fields are required");
        return false;
    }

    //alert("Login successful");
    console.log("Login clicked. Username: " + username + ", Password: " + password);
    return true;
}

function register() {

    let name = document.getElementById("registerName").value.trim();
    let email = document.getElementById("registerEmail").value.trim();
    let username = document.getElementById("registerUsername").value.trim();
    let password = document.getElementById("registerPassword").value;

    if (name === "" || email === "" || username === "" || password === "") {
        alert("All fields are required");
        return false;
    }

    let emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailPattern.test(email)) {
        alert("Invalid email address");
        return false;
    }

    let usernamePattern = /^[a-zA-Z0-9]+$/;

    if (!usernamePattern.test(username)) {
        alert("Username should not contain special characters");
        return false;
    }

    let passwordPattern = /^(?=.*[A-Z])(?=.*[0-9]).{8,}$/;

    if (!passwordPattern.test(password)) {
        alert("Password must contain at least 8 characters, one uppercase letter and one number");
        return false;
    }

    console.log(
        "Register clicked. Name: " + name +
        ", Email: " + email +
        ", Username: " + username +
        ", Password: " + password
    );
    return true;
}

if (typeof module !== "undefined" && module.exports) {
    module.exports = { login, register };
}