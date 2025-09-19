import React, {useEffect, useState} from 'react';
import axios from 'axios';
export default function Preview(){
  const [nodes, setNodes] = useState([]);
  useEffect(()=>{
    axios.get('/out/sample_output.jsonld').then(r=>{
      // crude preview of JSON-LD nodes if available
      setNodes(r.data.nodes || []);
    }).catch(()=>{});
  },[]);
  return (<div><h3>Preview</h3><pre>{JSON.stringify(nodes.slice(0,10), null, 2)}</pre></div>);
}
