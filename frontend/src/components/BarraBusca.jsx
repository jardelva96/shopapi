import { useState } from 'react';

/**
 * BarraBusca — input controlado que chama onBuscar(termo) ao submeter.
 *
 * "Controlado" significa que o React gerencia o valor do input
 * (via useState), ao invés de deixar o DOM controlar.
 */
export function BarraBusca({ onBuscar }) {
  const [termo, setTermo] = useState('');

  const submeter = (e) => {
    e.preventDefault();
    onBuscar(termo.trim());
  };

  return (
    <form
      onSubmit={submeter}
      style={{ display: 'flex', gap: 8, margin: '16px 0' }}
    >
      <input
        type="text"
        value={termo}
        onChange={(e) => setTermo(e.target.value)}
        placeholder="Buscar produto pelo nome…"
        style={{
          flex: 1,
          padding: '10px 14px',
          border: '1px solid #ccc',
          borderRadius: 6,
          fontSize: 15,
        }}
      />
      <button
        type="submit"
        style={{
          padding: '10px 18px',
          background: '#1565C0',
          color: '#fff',
          border: 'none',
          borderRadius: 6,
          cursor: 'pointer',
          fontWeight: 600,
        }}
      >
        Buscar
      </button>
      {termo && (
        <button
          type="button"
          onClick={() => { setTermo(''); onBuscar(''); }}
          style={{
            padding: '10px 14px',
            background: '#f4f4f4',
            color: '#333',
            border: '1px solid #ddd',
            borderRadius: 6,
            cursor: 'pointer',
          }}
        >
          Limpar
        </button>
      )}
    </form>
  );
}
