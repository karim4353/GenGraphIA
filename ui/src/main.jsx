import React from 'react';
import { createRoot } from 'react-dom/client';
import GeneratorConfig from './pages/GeneratorConfig';
import Preview from './pages/Preview';

function App(){
  return (<div style={{padding:20}}><h2>GenGraphIA Preview</h2><GeneratorConfig/><Preview/></div>);
}
createRoot(document.getElementById('root')).render(<App/>);
