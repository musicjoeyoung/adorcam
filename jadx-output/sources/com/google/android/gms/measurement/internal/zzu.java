package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzoc;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.2 */
/* JADX INFO: loaded from: classes3.dex */
final class zzu extends zzmx {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzw> zzc;
    private Long zzd;
    private Long zze;

    private final zzw zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzw zzwVar = new zzw(this, this.zza);
        this.zzc.put(num, zzwVar);
        return zzwVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzmx
    protected final boolean zzc() {
        return false;
    }

    final List<com.google.android.gms.internal.measurement.zzfn.zzd> zza(String str, List<com.google.android.gms.internal.measurement.zzfn.zzf> list, List<com.google.android.gms.internal.measurement.zzfn.zzo> list2, Long l, Long l2) {
        return zza(str, list, list2, l, l2, false);
    }

    final List<com.google.android.gms.internal.measurement.zzfn.zzd> zza(String str, List<com.google.android.gms.internal.measurement.zzfn.zzf> list, List<com.google.android.gms.internal.measurement.zzfn.zzo> list2, Long l, Long l2, boolean z) {
        boolean z2;
        Map<Integer, com.google.android.gms.internal.measurement.zzfn.zzm> map;
        List<com.google.android.gms.internal.measurement.zzff.zzb> list3;
        Iterator it;
        Map<Integer, List<Integer>> map2;
        Iterator<Integer> it2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator<com.google.android.gms.internal.measurement.zzfn.zzf> it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(it3.next().zzg())) {
                z2 = true;
                break;
            }
        }
        boolean z3 = zzoc.zza() && zze().zzf(this.zza, zzbf.zzbk);
        boolean z4 = zzoc.zza() && zze().zzf(this.zza, zzbf.zzbj);
        if (z2) {
            zzal zzalVarZzh = zzh();
            String str2 = this.zza;
            zzalVarZzh.zzal();
            zzalVarZzh.zzt();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                zzalVarZzh.e_().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                zzalVarZzh.zzj().zzg().zza("Error resetting session-scoped event counts. appId", zzfw.zza(str2), e);
            }
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> mapEmptyMap = Collections.emptyMap();
        if (z4 && z3) {
            mapEmptyMap = zzh().zzm(this.zza);
        }
        Map<Integer, com.google.android.gms.internal.measurement.zzfn.zzm> mapZzl = zzh().zzl(this.zza);
        if (!mapZzl.isEmpty()) {
            HashSet hashSet = new HashSet(mapZzl.keySet());
            if (z2) {
                String str3 = this.zza;
                Map<Integer, List<Integer>> mapZzn = zzh().zzn(this.zza);
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzl);
                ArrayMap arrayMap = new ArrayMap();
                if (!mapZzl.isEmpty()) {
                    Iterator<Integer> it4 = mapZzl.keySet().iterator();
                    while (it4.hasNext()) {
                        Integer next = it4.next();
                        next.intValue();
                        com.google.android.gms.internal.measurement.zzfn.zzm zzmVar = mapZzl.get(next);
                        List<Integer> list4 = mapZzn.get(next);
                        if (list4 == null || list4.isEmpty()) {
                            map2 = mapZzn;
                            it2 = it4;
                            arrayMap.put(next, zzmVar);
                        } else {
                            List<Long> listZza = g_().zza(zzmVar.zzi(), list4);
                            if (!listZza.isEmpty()) {
                                com.google.android.gms.internal.measurement.zzfn.zzm.zza zzaVarZzb = zzmVar.zzcc().zzb().zzb(listZza);
                                zzaVarZzb.zzd().zzd(g_().zza(zzmVar.zzk(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzfn.zze zzeVar : zzmVar.zzh()) {
                                    Map<Integer, List<Integer>> map3 = mapZzn;
                                    Iterator<Integer> it5 = it4;
                                    if (!list4.contains(Integer.valueOf(zzeVar.zza()))) {
                                        arrayList.add(zzeVar);
                                    }
                                    mapZzn = map3;
                                    it4 = it5;
                                }
                                map2 = mapZzn;
                                it2 = it4;
                                zzaVarZzb.zza().zza(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzfn.zzn zznVar : zzmVar.zzj()) {
                                    if (!list4.contains(Integer.valueOf(zznVar.zzb()))) {
                                        arrayList2.add(zznVar);
                                    }
                                }
                                zzaVarZzb.zzc().zzc(arrayList2);
                                arrayMap.put(next, (com.google.android.gms.internal.measurement.zzfn.zzm) ((com.google.android.gms.internal.measurement.zzjk) zzaVarZzb.zzai()));
                            }
                        }
                        mapZzn = map2;
                        it4 = it2;
                    }
                }
                map = arrayMap;
            } else {
                map = mapZzl;
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                Integer num = (Integer) it6.next();
                num.intValue();
                com.google.android.gms.internal.measurement.zzfn.zzm zzmVar2 = map.get(num);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                ArrayMap arrayMap2 = new ArrayMap();
                if (zzmVar2 != null && zzmVar2.zza() != 0) {
                    for (com.google.android.gms.internal.measurement.zzfn.zze zzeVar2 : zzmVar2.zzh()) {
                        if (zzeVar2.zzf()) {
                            arrayMap2.put(Integer.valueOf(zzeVar2.zza()), zzeVar2.zze() ? Long.valueOf(zzeVar2.zzb()) : null);
                        }
                    }
                }
                ArrayMap arrayMap3 = new ArrayMap();
                if (zzmVar2 != null && zzmVar2.zzc() != 0) {
                    Iterator<com.google.android.gms.internal.measurement.zzfn.zzn> it7 = zzmVar2.zzj().iterator();
                    while (it7.hasNext()) {
                        com.google.android.gms.internal.measurement.zzfn.zzn next2 = it7.next();
                        if (next2.zzf() && next2.zza() > 0) {
                            arrayMap3.put(Integer.valueOf(next2.zzb()), Long.valueOf(next2.zza(next2.zza() - 1)));
                        }
                        it7 = it7;
                        map = map;
                    }
                }
                Map<Integer, com.google.android.gms.internal.measurement.zzfn.zzm> map4 = map;
                if (zzmVar2 != null) {
                    int i = 0;
                    while (i < (zzmVar2.zzd() << 6)) {
                        if (zznl.zza(zzmVar2.zzk(), i)) {
                            it = it6;
                            zzj().zzp().zza("Filter already evaluated. audience ID, filter ID", num, Integer.valueOf(i));
                            bitSet2.set(i);
                            if (zznl.zza(zzmVar2.zzi(), i)) {
                                bitSet.set(i);
                            }
                            i++;
                            it6 = it;
                        } else {
                            it = it6;
                        }
                        arrayMap2.remove(Integer.valueOf(i));
                        i++;
                        it6 = it;
                    }
                }
                Iterator it8 = it6;
                com.google.android.gms.internal.measurement.zzfn.zzm zzmVar3 = mapZzl.get(num);
                if (z4 && z3 && (list3 = mapEmptyMap.get(num)) != null && this.zze != null && this.zzd != null) {
                    for (com.google.android.gms.internal.measurement.zzff.zzb zzbVar : list3) {
                        int iZzb = zzbVar.zzb();
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzbVar.zzi()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap2.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap3.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                    }
                }
                this.zzc.put(num, new zzw(this, this.zza, zzmVar3, bitSet, bitSet2, arrayMap2, arrayMap3));
                it6 = it8;
                mapZzl = mapZzl;
                map = map4;
                mapEmptyMap = mapEmptyMap;
            }
        }
        if (com.google.android.gms.internal.measurement.zznk.zza() && zze().zzf(null, zzbf.zzcv)) {
            zza(list, z);
            if (z) {
                return new ArrayList();
            }
            zza(list2);
            return zzu();
        }
        zza(list, true);
        zza(list2);
        return zzu();
    }

    private final List<com.google.android.gms.internal.measurement.zzfn.zzd> zzu() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.zzc.keySet();
        setKeySet.removeAll(this.zzb);
        for (Integer num : setKeySet) {
            int iIntValue = num.intValue();
            zzw zzwVar = this.zzc.get(num);
            Preconditions.checkNotNull(zzwVar);
            com.google.android.gms.internal.measurement.zzfn.zzd zzdVarZza = zzwVar.zza(iIntValue);
            arrayList.add(zzdVarZza);
            zzal zzalVarZzh = zzh();
            String str = this.zza;
            com.google.android.gms.internal.measurement.zzfn.zzm zzmVarZzd = zzdVarZza.zzd();
            zzalVarZzh.zzal();
            zzalVarZzh.zzt();
            Preconditions.checkNotEmpty(str);
            Preconditions.checkNotNull(zzmVarZzd);
            byte[] bArrZzbz = zzmVarZzd.zzbz();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrZzbz);
            try {
                if (zzalVarZzh.e_().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzalVarZzh.zzj().zzg().zza("Failed to insert filter results (got -1). appId", zzfw.zza(str));
                }
            } catch (SQLiteException e) {
                zzalVarZzh.zzj().zzg().zza("Error storing filter results. appId", zzfw.zza(str), e);
            }
        }
        return arrayList;
    }

    zzu(zznc zzncVar) {
        super(zzncVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(List<com.google.android.gms.internal.measurement.zzfn.zzf> list, boolean z) {
        zzaz zzazVar;
        zzy zzyVar;
        Integer num;
        Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> map;
        long j;
        if (list.isEmpty()) {
            return;
        }
        String str = null;
        zzy zzyVar2 = new zzy(this);
        ArrayMap arrayMap = new ArrayMap();
        for (com.google.android.gms.internal.measurement.zzfn.zzf zzfVar : list) {
            com.google.android.gms.internal.measurement.zzfn.zzf zzfVarZza = zzyVar2.zza(this.zza, zzfVar);
            if (zzfVarZza != null) {
                zzal zzalVarZzh = zzh();
                String str2 = this.zza;
                String strZzg = zzfVarZza.zzg();
                zzaz zzazVarZzd = zzalVarZzh.zzd(str2, zzfVar.zzg());
                if (zzazVarZzd == null) {
                    zzalVarZzh.zzj().zzu().zza("Event aggregate wasn't created during raw event logging. appId, event", zzfw.zza(str2), zzalVarZzh.zzi().zza(strZzg));
                    zzazVar = new zzaz(str2, zzfVar.zzg(), 1L, 1L, 1L, zzfVar.zzd(), 0L, null, null, null, null);
                } else {
                    zzazVar = new zzaz(zzazVarZzd.zza, zzazVarZzd.zzb, zzazVarZzd.zzc + 1, zzazVarZzd.zzd + 1, zzazVarZzd.zze + 1, zzazVarZzd.zzf, zzazVarZzd.zzg, zzazVarZzd.zzh, zzazVarZzd.zzi, zzazVarZzd.zzj, zzazVarZzd.zzk);
                }
                zzaz zzazVar2 = zzazVar;
                zzh().zza(zzazVar2);
                if (!com.google.android.gms.internal.measurement.zznk.zza() || !zze().zzf(str, zzbf.zzcv) || !z) {
                    long j2 = zzazVar2.zzc;
                    String strZzg2 = zzfVarZza.zzg();
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> mapZzf = (Map) arrayMap.get(strZzg2);
                    if (mapZzf == null) {
                        mapZzf = zzh().zzf(this.zza, strZzg2);
                        arrayMap.put(strZzg2, mapZzf);
                    }
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> map2 = mapZzf;
                    Iterator<Integer> it = map2.keySet().iterator();
                    while (it.hasNext()) {
                        Integer next = it.next();
                        int iIntValue = next.intValue();
                        if (this.zzb.contains(next)) {
                            zzj().zzp().zza("Skipping failed audience ID", next);
                        } else {
                            Iterator<com.google.android.gms.internal.measurement.zzff.zzb> it2 = map2.get(next).iterator();
                            boolean zZza = true;
                            while (true) {
                                if (!it2.hasNext()) {
                                    zzyVar = zzyVar2;
                                    num = next;
                                    map = map2;
                                    j = j2;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.zzff.zzb next2 = it2.next();
                                zzaa zzaaVar = new zzaa(this, this.zza, iIntValue, next2);
                                zzyVar = zzyVar2;
                                num = next;
                                int i = iIntValue;
                                map = map2;
                                j = j2;
                                zZza = zzaaVar.zza(this.zzd, this.zze, zzfVarZza, j2, zzazVar2, zza(iIntValue, next2.zzb()));
                                if (zZza) {
                                    zza(num).zza(zzaaVar);
                                    next = num;
                                    zzyVar2 = zzyVar;
                                    iIntValue = i;
                                    map2 = map;
                                    j2 = j;
                                } else {
                                    this.zzb.add(num);
                                    break;
                                }
                            }
                            if (!zZza) {
                                this.zzb.add(num);
                            }
                            zzyVar2 = zzyVar;
                            map2 = map;
                            j2 = j;
                            str = null;
                        }
                    }
                }
            }
        }
    }

    private final void zza(List<com.google.android.gms.internal.measurement.zzfn.zzo> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        for (com.google.android.gms.internal.measurement.zzfn.zzo zzoVar : list) {
            String strZzg = zzoVar.zzg();
            Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zze>> mapZzg = (Map) arrayMap.get(strZzg);
            if (mapZzg == null) {
                mapZzg = zzh().zzg(this.zza, strZzg);
                arrayMap.put(strZzg, mapZzg);
            }
            for (Integer num : mapZzg.keySet()) {
                int iIntValue = num.intValue();
                if (this.zzb.contains(num)) {
                    zzj().zzp().zza("Skipping failed audience ID", num);
                    break;
                }
                boolean zZza = true;
                for (com.google.android.gms.internal.measurement.zzff.zze zzeVar : mapZzg.get(num)) {
                    if (zzj().zza(2)) {
                        zzj().zzp().zza("Evaluating filter. audience, filter, property", num, zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null, zzi().zzc(zzeVar.zze()));
                        zzj().zzp().zza("Filter definition", g_().zza(zzeVar));
                    }
                    if (!zzeVar.zzi() || zzeVar.zza() > 256) {
                        zzj().zzu().zza("Invalid property filter ID. appId, id", zzfw.zza(this.zza), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
                        zZza = false;
                        break;
                    }
                    zzac zzacVar = new zzac(this, this.zza, iIntValue, zzeVar);
                    zZza = zzacVar.zza(this.zzd, this.zze, zzoVar, zza(iIntValue, zzeVar.zza()));
                    if (zZza) {
                        zza(num).zza(zzacVar);
                    } else {
                        this.zzb.add(num);
                        break;
                    }
                }
                if (!zZza) {
                    this.zzb.add(num);
                }
            }
        }
    }

    private final boolean zza(int i, int i2) {
        zzw zzwVar = this.zzc.get(Integer.valueOf(i));
        if (zzwVar == null) {
            return false;
        }
        return zzwVar.zzd.get(i2);
    }
}
