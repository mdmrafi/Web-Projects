// Wait for the HTML document to be fully loaded before running the script
document.addEventListener('DOMContentLoaded', function () {

    // Get references to the elements we need to interact with
    const userTypeSelect = document.getElementById('userType');
    const usernameLabel = document.getElementById('usernameLabel');
    const usernameInput = document.getElementById('usernameInput');

    // Add an event listener to the dropdown that fires when its value changes
    userTypeSelect.addEventListener('change', function () {
        const selectedValue = userTypeSelect.value;

        // Use a switch statement to update the text based on the selection
        switch (selectedValue) {
            case 'student':
                usernameLabel.textContent = "Student's Username:";
                usernameInput.placeholder = "Enter Student's Username";
                break;
            case 'teacher':
                usernameLabel.textContent = "Teacher's Username:";
                usernameInput.placeholder = "Enter Teacher's Username";
                break;
            case 'admin':
                usernameLabel.textContent = "Admin's Username:";
                usernameInput.placeholder = "Enter Admin's Username";
                break;
        }
    });

});