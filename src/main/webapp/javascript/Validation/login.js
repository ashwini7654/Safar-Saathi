function
    validateForm() {
        var email = document.getElementById("email").value.trim();
        var password = document.getElementById("password").value.trim();
        

        if (email == "" || password == "" ) {
            alert("All fields must be filled out");
            return false;
        }
       

        // Add more validation as needed
        return true;
    }