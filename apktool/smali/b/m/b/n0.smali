.class public Lb/m/b/n0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb/m/b/r0$a;

.field public final synthetic c:Lb/m/b/m;

.field public final synthetic d:Lb/i/f/a;


# direct methods
.method public constructor <init>(Lb/m/b/r0$a;Lb/m/b/m;Lb/i/f/a;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/n0;->b:Lb/m/b/r0$a;

    iput-object p2, p0, Lb/m/b/n0;->c:Lb/m/b/m;

    iput-object p3, p0, Lb/m/b/n0;->d:Lb/i/f/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb/m/b/n0;->b:Lb/m/b/r0$a;

    iget-object v1, p0, Lb/m/b/n0;->c:Lb/m/b/m;

    iget-object v2, p0, Lb/m/b/n0;->d:Lb/i/f/a;

    check-cast v0, Lb/m/b/c0$d;

    invoke-virtual {v0, v1, v2}, Lb/m/b/c0$d;->a(Lb/m/b/m;Lb/i/f/a;)V

    return-void
.end method
