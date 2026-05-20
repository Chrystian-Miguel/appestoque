import React, { useState, useEffect } from 'react';
import { productService } from '../services/productService';
import { Trash2, Edit } from 'lucide-react';

const ProductList = ({ onEdit }) => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);

  const fetchProducts = async () => {
    setLoading(true);
    try {
      const data = await productService.getAll();
      setProducts(data);
    } catch (error) {
      console.error("Erro ao carregar produtos:", error);
      alert("Falha ao carregar os produtos.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProducts();
  }, []);

  const handleDelete = async (id) => {
    if (window.confirm("Tem certeza que deseja excluir este produto?")) {
      try {
        await productService.deleteProduct(id);
        fetchProducts();
      } catch (error) {
        console.error("Erro ao deletar:", error);
        alert("Erro ao excluir o produto.");
      }
    }
  };

  return (
    <div style={{ padding: '20px', maxWidth: '800px', margin: '0 auto' }}>
      <h2>Lista de Produtos</h2>

      {loading ? (
        <p>Carregando...</p>
      ) : products.length === 0 ? (
        <p>Nenhum produto cadastrado.</p>
      ) : (
        <table style={{ width: '100%', borderCollapse: 'collapse', marginTop: '20px', background: '#fff', boxShadow: '0 2px 4px rgba(0,0,0,0.1)' }}>
          <thead>
            <tr style={{ background: '#eee', textAlign: 'left' }}>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd' }}>Nome</th>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd' }}>Preço de Venda</th>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd' }}>Ingredientes</th>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd', width: '100px' }}>Ações</th>
            </tr>
          </thead>
          <tbody>
            {products.map((prod) => (
              <tr key={prod.id} style={{ borderBottom: '1px solid #ddd' }}>
                <td style={{ padding: '10px' }}>{prod.name}</td>
                <td style={{ padding: '10px' }}>
                  {new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' }).format(prod.price)}
                </td>
                <td style={{ padding: '10px' }}>
                  <ul style={{ margin: 0, paddingLeft: '20px' }}>
                    {prod.materialsRequired && prod.materialsRequired.map(rm => (
                        <li key={rm.id}>
                            {rm.rawMaterialName} (Qtd: {rm.quantityRequired})
                        </li>
                    ))}
                  </ul>
                </td>
                <td style={{ padding: '10px', textAlign: 'center' }}>
                  <button onClick={() => onEdit && onEdit(prod)} style={{ background: 'transparent', color: '#007bff', border: 'none', cursor: 'pointer', padding: '5px', marginRight: '5px' }}>
                    <Edit size={18} />
                  </button>
                  <button onClick={() => handleDelete(prod.id)} style={{ background: 'transparent', color: '#dc3545', border: 'none', cursor: 'pointer', padding: '5px' }}>
                    <Trash2 size={18} />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default ProductList;