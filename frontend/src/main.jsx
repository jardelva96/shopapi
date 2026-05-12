import React from 'react';
import ReactDOM from 'react-dom/client';
import App from './App.jsx';

/*
 * main.jsx — ponto de entrada do React.
 *
 *  1. Pega o elemento <div id="root"> do index.html
 *  2. Pede ao React para renderizar o componente <App /> dentro dele
 *  3. <React.StrictMode> dispara checagens extras em desenvolvimento
 *     (não impacta produção).
 */
ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
