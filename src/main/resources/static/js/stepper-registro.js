const steps = document.querySelectorAll(".stepper-item");
const contents = document.querySelectorAll(".fade-step");
const nextBtns = document.querySelectorAll(".next-btn");
const prevBtns = document.querySelectorAll(".prev-btn");

let currentStep = 1;

function showStep(step) {
    contents.forEach((el) => {
        el.classList.remove("active");
        if (parseInt(el.dataset.step) === step) el.classList.add("active");
    });

    steps.forEach((el) => {
        el.classList.remove("active", "completed");
        const s = parseInt(el.dataset.step);
        if (s < step) el.classList.add("completed");
        else if (s === step) el.classList.add("active");
    });

    currentStep = step;
}

nextBtns.forEach((btn) => {
    btn.addEventListener("click", () => {
        if (currentStep < steps.length) {
            showStep(currentStep + 1);
        }
    });
});

prevBtns.forEach((btn) => {
    btn.addEventListener("click", () => {
        if (currentStep > 1) {
            showStep(currentStep - 1);
        }
    });
});

document.getElementById("formularioStepper").addEventListener("submit", function (e) {
    const formulario = this;
    const toastTexto = document.getElementById("toastTexto");
    const toastElemento = document.getElementById("toastMensaje");
    const toast = new bootstrap.Toast(toastElemento);

    if (!formulario.checkValidity()) {
        e.preventDefault();
        e.stopPropagation();
        formulario.classList.add('was-validated');

        toastElemento.className = "toast border-0 shadow-lg rounded-4 bg-warning-subtle text-dark";
        toastTexto.innerHTML = `
            <i class="bi bi-exclamation-circle-fill text-warning fs-3"></i>
            Por favor, completa todos los campos obligatorios.
        `;
        toast.show();
    } else {
        e.preventDefault();

        toastElemento.className = "toast border-0 shadow-lg rounded-4 bg-success-subtle text-dark";
        toastTexto.innerHTML = `
            <i class="bi bi-check-circle-fill text-success fs-3"></i>
            Servicio registrado correctamente.
        `;
        toast.show();
    }
});



