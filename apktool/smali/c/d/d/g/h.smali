.class public final synthetic Lc/d/d/g/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/j/a;


# instance fields
.field public final a:Lc/d/d/g/k;

.field public final b:Lc/d/d/g/d;


# direct methods
.method public constructor <init>(Lc/d/d/g/k;Lc/d/d/g/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/d/g/h;->a:Lc/d/d/g/k;

    iput-object p2, p0, Lc/d/d/g/h;->b:Lc/d/d/g/d;

    return-void
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/d/g/h;->a:Lc/d/d/g/k;

    iget-object v1, p0, Lc/d/d/g/h;->b:Lc/d/d/g/d;

    .line 1
    sget v2, Lc/d/d/g/k;->e:I

    .line 2
    iget-object v2, v1, Lc/d/d/g/d;->e:Lc/d/d/g/f;

    .line 3
    new-instance v3, Lc/d/d/g/v;

    invoke-direct {v3, v1, v0}, Lc/d/d/g/v;-><init>(Lc/d/d/g/d;Lc/d/d/g/e;)V

    invoke-interface {v2, v3}, Lc/d/d/g/f;->a(Lc/d/d/g/e;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
