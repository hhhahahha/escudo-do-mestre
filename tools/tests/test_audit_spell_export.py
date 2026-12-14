import json,sys,tempfile,unittest,zipfile
from pathlib import Path
TOOLS=Path(__file__).resolve().parents[1]
sys.path.insert(0,str(TOOLS))
from audit_spell_export import audit_archive,render_markdown

def spell(i,n,s="SRD 5.2.1",**kw):
 d={"id":i,"name":n,"level":1,"school":"Abjuração","castingTime":"1 ação","range":"Toque","components":"V, S","duration":"Instantânea","classes":"Mago","description":"Resumo","source":s,"custom":False,"englishName":n,"mechanics":"Regra"}; d.update(kw); return d
def make(path,a=None,b=None):
 sets={"55e":("5.5e",a if a is not None else [spell("55-a","Escudo")]),"5e":("5e",b if b is not None else [spell("5e-a","Armadura","SRD 5.1")])}
 with zipfile.ZipFile(path,"w") as z:
  for folder,(edition,records) in sets.items():
   groups={}
   for x in records: groups.setdefault(x["source"],[]).append(x)
   entries=[]
   for i,(source,rs) in enumerate(groups.items()):
    fn=f"s{i}.json"; z.writestr(f"{folder}/{fn}",json.dumps(rs)); entries.append({"source":source,"sourceAliases":[source],"file":fn,"recordCount":len(rs)})
   z.writestr(f"{folder}/index.json",json.dumps({"edition":edition,"schemaVersion":1,"recordCount":len(records),"sourceCount":len(entries),"sources":entries}))
class AuditTests(unittest.TestCase):
 def check(self,**kw):
  with tempfile.TemporaryDirectory() as d:
   f=Path(d)/"a.zip"; make(f,**kw); return audit_archive(f)
 def test_valid_both_editions(self): self.assertEqual(self.check()["status"],"passed")
 def test_duplicate_ids_fail(self): self.assertTrue(any("ID duplicado" in e for e in self.check(a=[spell("55-x","A"),spell("55-x","B")])["editions"][0]["errors"]))
 def test_wrong_edition_id_fails(self): self.assertTrue(any("ID 2014" in e for e in self.check(a=[spell("5e-x","A")])["editions"][0]["errors"]))
 def test_reprint_name_warns_without_deleting(self):
  r=self.check(a=[spell("55-a","Controlar Chamas","EEPC"),spell("55-b","Controlar Chamas","XGE")]); self.assertTrue(any("Possível reimpressão/variante" in x for x in r["editions"][0]["warnings"]))
 def test_placeholder_and_missing_mechanics_warn(self):
  r=self.check(a=[spell("55-a","Provisória",classes="Conforme a lista de classes da fonte oficial",mechanics="")]); self.assertGreater(r["warningCount"],0); self.assertIn("licença",render_markdown(r).lower())
if __name__=="__main__": unittest.main(verbosity=2)
