document.getElementById("registerForm").addEventListener("submit", function (e) {
    e.preventDefault(); // stop normal form submit

    const userData = {
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        email: document.getElementById("email").value,
        phone: document.getElementById("phone").value,
        password: document.getElementById("password").value
    };

    fetch("http://localhost:8080/api/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(userData)
    })
    .then(async response => {
            const body = await response.json();

            if (!response.ok) {
                throw body;   // ⬅️ force catch block
            }

            return body;
        })
        .then(result => {
            alert("Registration successful ✅");
            console.log(result);
        })
        .catch(errors => {
            console.error("Validation errors:", errors);
            alert("Registration failed ❌ Check input fields");
        });
});
