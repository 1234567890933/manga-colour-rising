.class public final synthetic Lc/d/b/a/a/v/a/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ss;


# instance fields
.field public final b:Lc/d/b/a/a/v/a/o;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/a/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/v/a/g;->b:Lc/d/b/a/a/v/a/o;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/a/v/a/g;->b:Lc/d/b/a/a/v/a/o;

    iget-object p1, p1, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->F()V

    :cond_0
    return-void
.end method
