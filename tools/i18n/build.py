import json,glob,importlib.util,re
M=json.load(open('M.json'))
T={}
for f in sorted(glob.glob('t0*.py')):
    sp=importlib.util.spec_from_file_location('m',f);m=importlib.util.module_from_spec(sp);sp.loader.exec_module(m);T.update(m.T)
he={};fr={}
miss=[]
for i,en in enumerate(M):
    if i not in T: miss.append(i);continue
    h,f=T[i]
    if '{left}' in en:
        for e2,h2,f2 in [('{N} shiurim','{N} שיעורים','{N} chiourim'),('{N} shiur','{N} שיעורים','{N} chiour')]:
            he[en.replace('{left}',e2)]=h.replace('{left}',h2);fr[en.replace('{left}',e2)]=f.replace('{left}',f2)
        continue
    for k in ['{d}','{pw}','{cw}']: en=en.replace(k,'{N}')
    he[en]=h;fr[en]=f
print('translated',len(he),'missing',len(miss))
open(__import__('os').path.join(__import__('os').path.dirname(__file__),'..','..','i18n/')+'he.json','w').write(json.dumps(he,ensure_ascii=False,separators=(',',':')))
open(__import__('os').path.join(__import__('os').path.dirname(__file__),'..','..','i18n/')+'fr.json','w').write(json.dumps(fr,ensure_ascii=False,separators=(',',':')))
