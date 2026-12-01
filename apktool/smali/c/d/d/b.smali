.class public final synthetic Lc/d/d/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/j/a;


# instance fields
.field public final a:Lc/d/d/c;

.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lc/d/d/c;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/d/b;->a:Lc/d/d/c;

    iput-object p2, p0, Lc/d/d/b;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/d/b;->a:Lc/d/d/c;

    iget-object v1, p0, Lc/d/d/b;->b:Landroid/content/Context;

    .line 1
    sget-object v2, Lc/d/d/c;->i:Ljava/lang/Object;

    new-instance v2, Lc/d/d/l/a;

    invoke-virtual {v0}, Lc/d/d/c;->c()Ljava/lang/String;

    move-result-object v3

    iget-object v0, v0, Lc/d/d/c;->d:Lc/d/d/g/k;

    const-class v4, Lc/d/d/h/c;

    invoke-virtual {v0, v4}, Lc/d/d/g/a;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/d/h/c;

    invoke-direct {v2, v1, v3, v0}, Lc/d/d/l/a;-><init>(Landroid/content/Context;Ljava/lang/String;Lc/d/d/h/c;)V

    return-object v2
.end method
