const lineas = document.getElementById('lineas');
const crear = document.getElementById('crear');
const aviso = document.getElementById('aviso');
const botones = document.querySelectorAll('button[data-tipo]');

for (const boton of botones) {
  boton.onclick = function () {
    agregarLinea(boton);
  };
}


function actualizarEstado() {
  const vacio = lineas.children.length === 0;
  crear.disabled = vacio;
  aviso.hidden = !vacio;
}

function agregarLinea(boton) {
  const tipo = boton.dataset.tipo;
  const plantilla = document.getElementById('linea');
  const fila = plantilla.content.firstElementChild.cloneNode(true);


  const opciones = document.getElementById(tipo);  // coloca el desplegable antes de la cantidad.
  fila.prepend(opciones.content.cloneNode(true));

  const cantidad = fila.querySelector('input');
  if (tipo === 'producto') {
    cantidad.name = 'cantidadesProducto';
  } else {
    cantidad.name = 'cantidadesServicio';
  }

  const quitar = fila.querySelector('button');
  quitar.onclick = function () {
    fila.remove();
    actualizarEstado();
    boton.focus();
  };

  lineas.append(fila);
  actualizarEstado();
  fila.querySelector('select').focus();
}
