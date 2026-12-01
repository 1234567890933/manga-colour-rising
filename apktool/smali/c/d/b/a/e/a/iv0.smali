.class public final Lc/d/b/a/e/a/iv0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DelegateT:",
        "Ljava/lang/Object;",
        "AdapterT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hv0<",
        "TAdapterT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/hv0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/hv0<",
            "TDelegateT;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/tp1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/tp1<",
            "TDelegateT;TAdapterT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hv0;Lc/d/b/a/e/a/tp1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hv0<",
            "TDelegateT;>;",
            "Lc/d/b/a/e/a/tp1<",
            "TDelegateT;TAdapterT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/iv0;->a:Lc/d/b/a/e/a/hv0;

    iput-object p2, p0, Lc/d/b/a/e/a/iv0;->b:Lc/d/b/a/e/a/tp1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/iv0;->a:Lc/d/b/a/e/a/hv0;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/hv0;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z

    move-result p1

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "TAdapterT;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/iv0;->a:Lc/d/b/a/e/a/hv0;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/hv0;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    iget-object p2, p0, Lc/d/b/a/e/a/iv0;->b:Lc/d/b/a/e/a/tp1;

    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, p2, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
