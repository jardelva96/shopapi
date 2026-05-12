/**
 * ProdutoCard — exibe um produto em formato de card.
 *
 * Recebe o produto via prop e renderiza nome, descrição,
 * preço e botão de "Adicionar".
 *
 * Props:
 *  - produto: { id, nome, descricao, preco, estoque, imagemUrl }
 *  - onAdicionar: callback chamado ao clicar no botão (opcional)
 */
const PLACEHOLDER =
  'https://via.placeholder.com/280x180?text=Sem+Imagem';

export function ProdutoCard({ produto, onAdicionar }) {
  const semEstoque = produto.estoque === 0;

  return (
    <div
      style={{
        background: '#fff',
        borderRadius: 10,
        boxShadow: '0 2px 8px rgba(0,0,0,0.08)',
        overflow: 'hidden',
        display: 'flex',
        flexDirection: 'column',
      }}
    >
      {/* Imagem do produto com fallback */}
      <img
        src={produto.imagemUrl || PLACEHOLDER}
        alt={produto.nome}
        onError={(e) => { e.currentTarget.src = PLACEHOLDER; }}
        style={{
          width: '100%',
          height: 180,
          objectFit: 'cover',
        }}
      />

      <div style={{ padding: 16, display: 'flex', flexDirection: 'column', flex: 1 }}>
        <h3 style={{ margin: '0 0 8px', color: '#1565C0', fontSize: 18 }}>
          {produto.nome}
        </h3>

        <p
          style={{
            color: '#555',
            fontSize: 14,
            lineHeight: 1.4,
            margin: 0,
            flex: 1,
            minHeight: 40,
          }}
        >
          {produto.descricao}
        </p>

        <div
          style={{
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            marginTop: 16,
          }}
        >
          <span
            style={{
              fontWeight: 'bold',
              color: '#E65100',
              fontSize: 20,
            }}
          >
            R$ {Number(produto.preco).toFixed(2)}
          </span>

          <span
            style={{
              fontSize: 12,
              color: semEstoque ? '#B71C1C' : '#1B5E20',
            }}
          >
            {semEstoque ? 'Sem estoque' : `${produto.estoque} em estoque`}
          </span>
        </div>

        {onAdicionar && (
          <button
            onClick={() => onAdicionar(produto)}
            disabled={semEstoque}
            style={{
              marginTop: 12,
              padding: '10px 14px',
              border: 'none',
              borderRadius: 6,
              cursor: semEstoque ? 'not-allowed' : 'pointer',
              background: semEstoque ? '#ccc' : '#1565C0',
              color: '#fff',
              fontWeight: 600,
            }}
          >
            {semEstoque ? 'Indisponível' : 'Adicionar'}
          </button>
        )}
      </div>
    </div>
  );
}
