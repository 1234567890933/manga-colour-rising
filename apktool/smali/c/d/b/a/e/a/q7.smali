.class public final synthetic Lc/d/b/a/e/a/q7;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# static fields
.field public static final a:Lc/d/b/a/e/a/f8;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/q7;

    invoke-direct {v0}, Lc/d/b/a/e/a/q7;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/q7;->a:Lc/d/b/a/e/a/f8;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/zq;

    sget-object v0, Lc/d/b/a/e/a/e8;->a:Lc/d/b/a/e/a/f8;

    const-string v0, "u"

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    if-nez p2, :cond_0

    const-string p1, "URL missing from click GMSG."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p1, p2}, Lc/d/b/a/e/a/e8;->a(Lc/d/b/a/e/a/ks;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance v0, Lc/d/b/a/a/v/b/k0;

    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/ks;

    invoke-interface {v1}, Lc/d/b/a/e/a/ks;->getContext()Landroid/content/Context;

    move-result-object v1

    check-cast p1, Lc/d/b/a/e/a/qs;

    invoke-interface {p1}, Lc/d/b/a/e/a/qs;->o()Lc/d/b/a/e/a/tm;

    move-result-object p1

    iget-object p1, p1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    invoke-direct {v0, v1, p1, p2}, Lc/d/b/a/a/v/b/k0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lc/d/b/a/a/v/b/z;->b()Lc/d/b/a/e/a/ct1;

    return-void
.end method
