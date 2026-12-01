.class public Lc/d/e/a0/g$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/e/a0/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/e/a0/g;->a(Lc/d/e/b0/a;)Lc/d/e/a0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/e/a0/t<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/e/j;

.field public final synthetic b:Ljava/lang/reflect/Type;


# direct methods
.method public constructor <init>(Lc/d/e/a0/g;Lc/d/e/j;Ljava/lang/reflect/Type;)V
    .locals 0

    iput-object p2, p0, Lc/d/e/a0/g$a;->a:Lc/d/e/j;

    iput-object p3, p0, Lc/d/e/a0/g$a;->b:Ljava/lang/reflect/Type;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/a0/g$a;->a:Lc/d/e/j;

    iget-object v1, p0, Lc/d/e/a0/g$a;->b:Ljava/lang/reflect/Type;

    invoke-interface {v0, v1}, Lc/d/e/j;->a(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
