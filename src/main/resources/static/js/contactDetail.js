document.addEventListener("DOMContentLoaded", () => {
    const btn = document.getElementById('forgotPassword');
    const clickText = "Click here!";
    const mailText = "lukas.bitschnau@student.fhv.at";

    btn.addEventListener('click', () => {
        if (btn.textContent === clickText) {
            btn.textContent = mailText;
        } else {
            btn.textContent = clickText;
        }
    });
});