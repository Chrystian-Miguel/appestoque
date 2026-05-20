import React, { useState, useEffect } from 'react';
import { productService } from '../services/productService';
import { Calculator, Package, AlertCircle, CircleDollarSign } from 'lucide-react';

const ProductionDashboard = () => {
  const [report, setReport] = useState(null);
  const [loading, setLoading] = useState(false);


  const loadProduction = async () => {
    setLoading(true);
    try {
      const data = await productService.calculateProduction();
      setReport(data);
    } catch (error) {
      console.error("Erro ao carregar produção", error);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ padding: '20px', fontFamily: 'sans-serif' }}>
      <header style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <h1>Dashboard de Produção</h1>
        <button 
          onClick={loadProduction}
          style={{ padding: '10px 20px', cursor: 'pointer', display: 'flex', alignItems: 'center', gap: '8px' }}
        >
          <Calculator size={20} />
          {loading ? 'Calculando...' : 'Calcular Melhor Produção'}
        </button>
      </header>

      <hr style={{ margin: '20px 0' }} />

      {report && (
        <div>
         
          <div style={{ background: '#e6f4ea', padding: '20px', borderRadius: '8px', marginBottom: '20px' }}>
            <div style={{ display: 'flex', alignItems: 'center', gap: '10px', color: '#1e7e34' }}>
              <CircleDollarSign size={32} />
              <div>
                <p style={{ margin: 0 }}>Lucro Estimado Total</p>
                <h2 style={{ margin: 0 }}>R$ {report.totalEstimatedValue?.toFixed(2)}</h2>
              </div>
            </div>
          </div>

          <h3>Produtos a Fabricar:</h3>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(250px, 1fr))', gap: '15px' }}>
       
       
            {report.manufacturedProducts.map((item, index) => (
              <div key={index} style={{ border: '1px solid #ddd', padding: '15px', borderRadius: '8px' }}>
                <div style={{ display: 'flex', alignItems: 'center', gap: '10px' }}>
                  <Package color="#2563eb" />
                  <strong style={{ fontSize: '1.1rem' }}>{item.productName}</strong>
                </div>
                <p style={{ color: '#666' }}>Quantidade: <strong>{item.quantityToProduce} unidades</strong></p>
              </div>
            ))}
          </div>
        </div>
      )}

      {!report && !loading && (
        <div style={{ textAlign: 'center', marginTop: '50px', color: '#888' }}>
          <AlertCircle size={48} style={{ marginBottom: '10px' }} />
          <p>Clique no botão para processar o estoque e calcular a produção.</p>
        </div>
      )}
    </div>
  );
};

export default ProductionDashboard;