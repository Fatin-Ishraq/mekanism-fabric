#!/usr/bin/env python3
"""Rewrite legacy (1.21.1-era) Mekanism item stack ingredients in generated recipe JSON to the 26.x shape.

1.21.1: {"count": N, "item": "ns:id"} / {"count": N, "tag": "ns:tag"}
26.x:   {"count": N, "ingredient": "ns:id"} / {"count": N, "ingredient": "#ns:tag"}

On 26.x recipes load as part of the registry stage, so one unparsable recipe aborts server startup.
Usage: fix_legacy_item_inputs.py [--check] <dir>...   (--check: only report, exit 1 if anything is legacy)
"""
import json, os, sys

def fix(o):
    n = 0
    if isinstance(o, dict):
        if 'count' in o and 'ingredient' not in o and 'amount' not in o and ('item' in o) != ('tag' in o):
            v = o.pop('item') if 'item' in o else '#' + o.pop('tag')
            o['ingredient'] = v
            n += 1
        for v in o.values():
            n += fix(v)
    elif isinstance(o, list):
        for v in o:
            n += fix(v)
    return n

def main(argv):
    check = '--check' in argv
    dirs = [a for a in argv if a != '--check']
    total = 0
    for d in dirs:
        for root, _, files in os.walk(d):
            if '/recipe' not in root.replace(os.sep, '/'):
                continue
            for f in sorted(files):
                if not f.endswith('.json'):
                    continue
                p = os.path.join(root, f)
                with open(p, encoding='utf-8') as fh:
                    data = json.load(fh)
                n = fix(data)
                if n:
                    total += 1
                    if check:
                        print('legacy item input:', p)
                    else:
                        with open(p, 'w', encoding='utf-8', newline='\n') as fh:
                            json.dump(data, fh, indent=2, ensure_ascii=False)
    print(('found' if check else 'fixed'), total, 'recipe file(s)')
    return 1 if check and total else 0

if __name__ == '__main__':
    sys.exit(main(sys.argv[1:]))
