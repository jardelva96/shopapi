import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

/*
 * Configuração do Vite.
 *
 * - "react()" habilita JSX e Fast Refresh.
 * - "server.port" fixa a porta 5173 (a mesma que o CORS do backend libera).
 * - "server.proxy" é opcional — permite chamar "/api" diretamente do front
 *   evitando configurar CORS no backend (já configurado mesmo assim).
 */
export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    open: true,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
});
