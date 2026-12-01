.class public final synthetic Lc/d/b/a/e/a/ks0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/ct1;

.field public final b:Lc/d/b/a/e/a/ct1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ks0;->a:Lc/d/b/a/e/a/ct1;

    iput-object p2, p0, Lc/d/b/a/e/a/ks0;->b:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ks0;->a:Lc/d/b/a/e/a/ct1;

    iget-object v1, p0, Lc/d/b/a/e/a/ks0;->b:Lc/d/b/a/e/a/ct1;

    new-instance v2, Lc/d/b/a/e/a/ws0;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/at0;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/us0;

    iget-object v3, v3, Lc/d/b/a/e/a/us0;->b:Lorg/json/JSONObject;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/us0;

    iget-object v1, v1, Lc/d/b/a/e/a/us0;->a:Lc/d/b/a/e/a/ai;

    invoke-direct {v2, v0, v3, v1}, Lc/d/b/a/e/a/ws0;-><init>(Lc/d/b/a/e/a/at0;Lorg/json/JSONObject;Lc/d/b/a/e/a/ai;)V

    return-object v2
.end method
