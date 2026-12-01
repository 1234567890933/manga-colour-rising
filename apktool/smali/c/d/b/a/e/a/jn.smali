.class public final Lc/d/b/a/e/a/jn;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/hn;

.field public final synthetic b:Lc/d/b/a/e/a/fn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jn;->a:Lc/d/b/a/e/a/hn;

    iput-object p2, p0, Lc/d/b/a/e/a/jn;->b:Lc/d/b/a/e/a/fn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/jn;->b:Lc/d/b/a/e/a/fn;

    invoke-interface {p1}, Lc/d/b/a/e/a/fn;->zza()V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/jn;->a:Lc/d/b/a/e/a/hn;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/hn;->a(Ljava/lang/Object;)V

    return-void
.end method
