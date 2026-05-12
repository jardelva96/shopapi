import { HomePage } from './pages/HomePage.jsx';

/**
 * App.jsx — componente raiz da aplicação.
 *
 * Em projetos maiores, aqui ficariam o React Router e providers
 * globais (Tema, Carrinho, Autenticação). Como este Vol.1 tem
 * apenas uma página, renderizamos a HomePage diretamente.
 */
export default function App() {
  return <HomePage />;
}
