document.addEventListener('DOMContentLoaded', function() {
    const showButton = document.getElementById('show-pending-btn');
    const pendingContainer = document.getElementById('pending-requests-container');

    // Check if both elements exist on the page
    if (showButton && pendingContainer) {
        showButton.addEventListener('click', function() {
            // Make the container visible
            pendingContainer.style.display = 'block';
            
            // Use a short timeout to allow the display property to apply before starting the fade-in transition
            setTimeout(() => {
                pendingContainer.style.opacity = '1';
            }, 10);

            // Smoothly scroll down to the container
            pendingContainer.scrollIntoView({ behavior: 'smooth' });
        });
    }
});