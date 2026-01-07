import { useEffect, useState } from 'react'
import './App.css'
import ProductList from './ProductList';

function App() {
  const [products, setProducts] = useState([]); // stores the product states
  const [categories, setCategories] = useState([]);

  const [selectedCategories, setSelectedCategories] = useState(null);
  const [searchTerm, setSearchTerm] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");

  // connecting the page to the backend, then fetching the data, then storing in the state
  useEffect(() => {
    // API call to fetch the products
    fetch('http://localhost:8080/api/products')
    .then(response => response.json())
    .then(data => setProducts(data));

    // API call to fetch the categories
    fetch('http://localhost:8080/api/categories')
    .then(response => response.json())
    .then(data => setCategories(data));
  }, []);
  return (
    <div className='container'>
        <div>
          {products.length ? (
            // Display Products using ProductList.jsx
            <ProductList products={products}/>
          ): (
            <p>No Products Found</p>
          )}
        </div>
    </div>
  )
}

export default App
