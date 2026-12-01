.class public final Lc/d/b/a/e/a/yf;
.super Lc/d/b/a/e/a/q6;
.source ""


# instance fields
.field public final b:Lc/d/b/a/a/y/b$c;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/y/b$c;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/q6;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yf;->b:Lc/d/b/a/a/y/b$c;

    return-void
.end method


# virtual methods
.method public final A0(Lc/d/b/a/e/a/a7;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/yf;->b:Lc/d/b/a/a/y/b$c;

    new-instance v1, Lc/d/b/a/e/a/xf;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/xf;-><init>(Lc/d/b/a/e/a/a7;)V

    invoke-interface {v0, v1}, Lc/d/b/a/a/y/b$c;->a(Lc/d/b/a/a/y/b;)V

    return-void
.end method
