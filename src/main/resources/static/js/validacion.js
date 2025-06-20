// Espera a que el DOM esté cargado
(function () {
    'use strict'

    // Obtener todos los formularios que necesitan validación
    const forms = document.querySelectorAll('.needs-validation')

    // Iterar sobre ellos y prevenir el envío si hay campos inválidos
    Array.from(forms).forEach(function (form) {
        form.addEventListener('submit', function (event) {
            if (!form.checkValidity()) {
                event.preventDefault()
                event.stopPropagation()
            }

            form.classList.add('was-validated')
        }, false)
    })
})();