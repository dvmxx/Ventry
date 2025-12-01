document.addEventListener("DOMContentLoaded", () => {
    const btn = document.getElementById('userMenuBtn');
    const menu = document.getElementById('userMenu');

    btn.addEventListener('click', () => {
        menu.classList.toggle('hidden');
    });

    document.addEventListener('click', (e) => {
        if (!btn.contains(e.target) && !menu.contains(e.target)) {
            menu.classList.add('hidden');
        }
    });

    //logout click
    const logoutLink = document.querySelector('#userMenu a[href="/logout"]');
    if (logoutLink) {
        logoutLink.addEventListener('click', (e) => {
            e.preventDefault(); //prevent default link nav

            fetch('/api/auth/logout', {
                method: 'POST',
                credentials: 'include' //include cookies in req
            })
                .then(response => {
                    if (response.ok) {
                        window.location.href = '/login'; //redirect to login page
                    } else {
                        console.error('Logout failed.');
                    }
                })
                .catch(error => {
                    console.error('Logout error: ', error);
                });
        });
    }
});
