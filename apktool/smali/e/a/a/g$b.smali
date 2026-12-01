.class public Le/a/a/g$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/g;->z0(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/g;


# direct methods
.method public constructor <init>(Le/a/a/g;)V
    .locals 0

    iput-object p1, p0, Le/a/a/g$b;->b:Le/a/a/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    sget-object p1, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    .line 2
    iget-object v0, p0, Le/a/a/g$b;->b:Le/a/a/g;

    iget-object v0, v0, Le/a/a/g;->l0:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, Le/a/a/g$b;->b:Le/a/a/g;

    invoke-virtual {p1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p1

    iget-object v1, p0, Le/a/a/g$b;->b:Le/a/a/g;

    const v2, 0x7f120027

    invoke-virtual {v1, v2}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :cond_0
    iget-object p1, p0, Le/a/a/g$b;->b:Le/a/a/g;

    .line 3
    iget-object v1, p1, Le/a/a/g;->k0:Le/a/a/g$c;

    .line 4
    iget-object p1, p1, Le/a/a/g;->l0:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v1, p1}, Le/a/a/g$c;->c(Ljava/lang/String;)V

    iget-object p1, p0, Le/a/a/g$b;->b:Le/a/a/g;

    .line 5
    invoke-virtual {p1, v0, v0}, Lb/m/b/l;->y0(ZZ)V

    return-void
.end method
