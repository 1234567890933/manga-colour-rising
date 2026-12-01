.class public Le/a/a/j$f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/j;->B0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:[Ljava/util/ArrayList;

.field public final synthetic c:Le/a/a/j;


# direct methods
.method public constructor <init>(Le/a/a/j;[Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Le/a/a/j$f;->c:Le/a/a/j;

    iput-object p2, p0, Le/a/a/j$f;->b:[Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 10

    iget-object v0, p0, Le/a/a/j$f;->b:[Ljava/util/ArrayList;

    iget-object v1, p0, Le/a/a/j$f;->c:Le/a/a/j;

    invoke-virtual {v1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    .line 1
    sget-boolean v2, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->s:Ljava/util/ArrayList;

    invoke-static {v1}, Ltech/maryandrew/mangacolorizer/Utils;->l(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v2

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-static {v1}, Ltech/maryandrew/mangacolorizer/Utils;->i(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v2

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    sget-object v2, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->toArray()[Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    if-nez v3, :cond_0

    invoke-static {v1}, Ltech/maryandrew/mangacolorizer/Utils;->o(Landroid/content/Context;)V

    :cond_0
    invoke-static {}, Ljava/util/Collections;->reverseOrder()Ljava/util/Comparator;

    move-result-object v1

    invoke-static {v2, v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    array-length v3, v2

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_3

    aget-object v6, v2, v5

    check-cast v6, Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sget-object v8, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v1, v8}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    sget-object v8, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    sget-object v8, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    sget-object v6, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-virtual {v6, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    new-instance v6, Le/a/a/c;

    invoke-direct {v6, v8}, Le/a/a/c;-><init>(Ljava/lang/String;)V

    sget-object v7, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    sget-object v7, Ltech/maryandrew/mangacolorizer/Utils;->s:Ljava/util/ArrayList;

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->s:Ljava/util/ArrayList;

    .line 2
    aput-object v1, v0, v4

    iget-object v0, p0, Le/a/a/j$f;->c:Le/a/a/j;

    invoke-virtual {v0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    if-nez v0, :cond_4

    return-void

    :cond_4
    iget-object v0, p0, Le/a/a/j$f;->c:Le/a/a/j;

    invoke-virtual {v0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    new-instance v1, Le/a/a/j$f$a;

    invoke-direct {v1, p0}, Le/a/a/j$f$a;-><init>(Le/a/a/j$f;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
