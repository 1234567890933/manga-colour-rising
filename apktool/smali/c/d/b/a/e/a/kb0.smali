.class public final synthetic Lc/d/b/a/e/a/kb0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/v70;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kb0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/kb0;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->B()Lc/d/b/a/a/v/a/o;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->B()Lc/d/b/a/a/v/a/o;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/a/v/a/o;->a()V

    :cond_0
    return-void
.end method
