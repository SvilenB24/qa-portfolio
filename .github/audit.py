#!/usr/bin/env python3
# -*- coding: utf-8 -*-
import io, json, os, re, sys

ROOT = '/home/user/qa-portfolio'
bad, ok = [], []

def read(p):
    with io.open(p, encoding='utf-8') as fh:
        return fh.read()

# ---------- 1. всяка относителна връзка във всеки README сочи към съществуващ файл
links = 0
for dirpath, dirnames, filenames in os.walk(ROOT):
    dirnames[:] = [d for d in dirnames if d != '.git']
    for name in filenames:
        if not name.endswith('.md'):
            continue
        p = os.path.join(dirpath, name)
        rel = os.path.relpath(p, ROOT)
        for target in re.findall(r'\]\((\.[^)\s]+)\)', read(p)):
            links += 1
            t = target.split('#')[0]
            resolved = os.path.normpath(os.path.join(dirpath, t))
            if not os.path.exists(resolved):
                bad.append('%s → счупена връзка: %s' % (rel, target))
if not any('счупена връзка' in b for b in bad):
    ok.append('всички %d относителни връзки сочат към съществуващи файлове' % links)

# ---------- 2. преброимите твърдения
coll = os.path.join(ROOT, 'testing/api-postman-ci/collections/dummyjson.postman_collection.json')
d = json.load(io.open(coll, encoding='utf-8'))

def count_requests(node):
    n = 0
    for item in node.get('item', []):
        if 'request' in item:
            n += 1
        n += count_requests(item)
    return n

reqs = count_requests(d)
asserts = json.dumps(d).count('pm.test(')
ok.append('dummyjson колекция: %d заявки · %d проверки' % (reqs, asserts))

inv = os.path.join(ROOT, 'testing/api-inv-bg/API-inv.bg.postman_collection.json')
if os.path.exists(inv):
    d2 = json.load(io.open(inv, encoding='utf-8'))
    r2, a2 = count_requests(d2), json.dumps(d2).count('pm.test(')
    ok.append('inv.bg колекция: %d заявки · %d проверки' % (r2, a2))
    root_readme = read(os.path.join(ROOT, 'README.md'))
    m = re.search(r'(\d+)[\s-]*request', root_readme)
    if m and int(m.group(1)) != r2:
        bad.append('README твърди %s заявки за inv.bg, а колекцията има %d' % (m.group(1), r2))

# ---------- 3. баг репорти, тест кейсове, дефекти
pdfs = len([f for f in os.listdir(os.path.join(ROOT, 'testing/bug-reports/jira-exports'))
            if f.endswith('.pdf')])
ok.append('баг репорти (PDF в jira-exports): %d' % pdfs)

tc = read(os.path.join(ROOT, 'testing/test-design/test-cases.md'))
n_tc = len(re.findall(r'^#+\s*TC-\d+|^\|\s*TC-\d+', tc, re.M))
ok.append('тест кейсове в test-cases.md: %d' % n_tc)
shots = len([f for f in os.listdir(os.path.join(ROOT, 'testing/test-design/screenshots'))
             if f.lower().endswith('.png')])
ok.append('скрийншота като доказателство: %d' % shots)

# ---------- 4. никакви тайни
SECRET = re.compile(r'(eyJ[A-Za-z0-9_\-]{20,}|ghp_[A-Za-z0-9]{20,}|["\']?(password|token|secret|apikey)["\']?\s*[:=]\s*["\'][^"\'{}\s]{8,})', re.I)
for dirpath, dirnames, filenames in os.walk(ROOT):
    dirnames[:] = [x for x in dirnames if x != '.git']
    for name in filenames:
        if not name.endswith(('.json', '.yml', '.yaml', '.md', '.java', '.js')):
            continue
        p = os.path.join(dirpath, name)
        if 'example' in name:
            continue
        for m in SECRET.finditer(read(p)):
            frag = m.group(0)[:50]
            if 'emilyspass' in frag or '{{' in frag:
                continue
            bad.append('%s → възможна тайна: %s' % (os.path.relpath(p, ROOT), frag))
if not any('тайна' in b for b in bad):
    ok.append('няма закачени пароли или токени')

# ---------- 5. CI workflow в корена
wf = os.path.join(ROOT, '.github/workflows/newman.yml')
if os.path.exists(wf):
    ok.append('CI workflow е в КОРЕНА — ще се изпълнява')
else:
    bad.append('няма workflow в корена — CI няма да се изпълни')
if os.path.exists(os.path.join(ROOT, 'testing/api-postman-ci/.github')):
    bad.append('остана мъртъв .github в подпапка')

# ---------- отчет
print('ОДИТ НА qa-portfolio')
print('=' * 58)
for o in ok:
    print('  ✅ %s' % o)
if bad:
    print()
    for b in bad:
        print('  ❌ %s' % b)
print('=' * 58)
sys.exit(1 if bad else 0)
