function showValidationMessage(message) {
    if (typeof alert === 'function') {
        alert(message);
    }
}

function login() {
    const usernameInput = document.getElementById('loginUsername');
    const passwordInput = document.getElementById('loginPassword');

    if (!usernameInput || !passwordInput) {
        showValidationMessage('Login form fields could not be found.');
        return false;
    }

    const username = usernameInput.value.trim();
    const password = passwordInput.value;

    if (!username || !password.trim()) {
        showValidationMessage('Username and password are required.');
        return false;
    }

    // Demonstration only. Never log credentials in a real application.
    console.log(`Login clicked. Username: ${username}, Password: ${password}`);
    return true;
}

function register() {
    const nameInput = document.getElementById('registerName');
    const emailInput = document.getElementById('registerEmail');
    const usernameInput = document.getElementById('registerUsername');
    const passwordInput = document.getElementById('registerPassword');

    if (!nameInput || !emailInput || !usernameInput || !passwordInput) {
        showValidationMessage('Registration form fields could not be found.');
        return false;
    }

    const name = nameInput.value.trim();
    const email = emailInput.value.trim();
    const username = usernameInput.value.trim();
    const password = passwordInput.value;

    if (!name || !email || !username || !password.trim()) {
        showValidationMessage('All registration fields are required.');
        return false;
    }

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email)) {
        showValidationMessage('Please enter a valid email address.');
        return false;
    }

    const usernamePattern = /^[a-zA-Z0-9]+$/;
    if (!usernamePattern.test(username)) {
        showValidationMessage('Username must contain only letters and numbers.');
        return false;
    }

    const passwordPattern = /^(?=.*[A-Z])(?=.*\d).{8,}$/;
    if (!passwordPattern.test(password)) {
        showValidationMessage('Password must be at least 8 characters long and contain at least one uppercase letter and one number.');
        return false;
    }

    // Demonstration only. Never log credentials in a real application.
    console.log(`Register clicked. Name: ${name}, Email: ${email}, Username: ${username}, Password: ${password}`);
    return true;
}

if (typeof module !== 'undefined' && module.exports) {
    module.exports = { login, register };
}
